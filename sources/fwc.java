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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class fwc {
    public static final Pattern a = Pattern.compile("@([a-zA-Z0-9_]{4,32})");
    public static awc b;
    public static WeakReference c;
    public static String d;
    public static WeakReference e;

    public static void a(dwc dwcVar, ArrayList arrayList, int i, ArrayList arrayList2, String str) {
        String M0;
        if (arrayList2.isEmpty()) {
            return;
        }
        arrayList.add(yrc.F(cn.M(14.0f)));
        arrayList.add(yrc.v(uo6.M0(i, null)));
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            int i3 = chat.participants_count;
            if (i3 > 0) {
                M0 = uo6.H(',', str, i3);
            } else {
                M0 = uo6.M0(fh2.V(chat) ? 2131752247 : 2131748277, null);
            }
            arrayList.add(cwc.i(chat, chat.title, M0, dwcVar.j == (-chat.id)));
        }
    }

    public static void b(dwc dwcVar, TLObject tLObject, String str, String str2, Runnable runnable) {
        Activity activity = dwcVar.a;
        z6c z6cVar = dwcVar.f;
        s79 s79Var = new s79(activity, (byte) 21);
        s79Var.setClipChildren(false);
        TLRPC.TL_shareThemeBackdropOption tL_shareThemeBackdropOption = dwcVar.e.backdrop;
        int[] c2 = tL_shareThemeBackdropOption == null ? f05.c(0) : new int[]{tL_shareThemeBackdropOption.center_color | (-16777216), tL_shareThemeBackdropOption.edge_color | (-16777216), tL_shareThemeBackdropOption.pattern_color | (-16777216), tL_shareThemeBackdropOption.text_color | (-16777216)};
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
        s79Var.addView(textView, eff.d(56, 56.0f, 49, -48.0f, 24.0f, 0.0f, -3.67f));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImageResource(R.drawable.msg_arrowright);
        imageView.setColorFilter(new PorterDuffColorFilter(d7c.q1(0.5f, d7c.u0(d7c.s6, z6cVar)), PorterDuff.Mode.SRC_IN));
        s79Var.addView(imageView, eff.d(28, 28.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
        yg0 yg0Var = new yg0(activity);
        yg0Var.setRoundRadius(cn.M(28.0f));
        if (tLObject == null) {
            yg0Var.setImageDrawable(m(activity, z6cVar));
        } else {
            le0 le0Var = new le0((z6c) null);
            le0Var.o(tLObject);
            yg0Var.g(tLObject, le0Var);
        }
        s79Var.addView(yg0Var, eff.d(56, 56.0f, 49, 48.0f, 24.0f, 0.0f, -3.67f));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, activity);
        ef efVar = alertDialog$Builder.a;
        efVar.P0 = -1.0f;
        efVar.Z = s79Var;
        efVar.V = str;
        efVar.X = cn.W2(str2);
        alertDialog$Builder.j(uo6.M0(2131746309, null), new l8a((Object) dwcVar, (Object) runnable, (byte) 27));
        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        w14 w14Var = alertDialog$Builder.o().n;
        if (w14Var == null || !(w14Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ((ViewGroup.MarginLayoutParams) w14Var.getLayoutParams()).topMargin -= cn.M(2.33f);
        w14Var.requestLayout();
    }

    public static void c(int i, String str, a05 a05Var, zm0 zm0Var) {
        c F = c.F(i);
        if (F.R()) {
            pe5 D = F.D();
            pg pgVar = new pg((Object) D, (Object) a05Var, i, (Object) str, (Object) r9, (Object) zm0Var, (byte) 14);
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
        tlb tlbVar = new tlb((byte) 3, i, (Object) F, (Object) a05Var, (Object) zm0Var, str);
        if (walletState != null) {
            tlbVar.run();
            return;
        }
        F.w.add(tlbVar);
        if (F.D == -1) {
            F.o0();
        }
    }

    public static awc d(final int i, h01 h01Var) {
        awc awcVar = b;
        if (awcVar != null && awcVar.a.get() == h01Var) {
            return b;
        }
        final awc awcVar2 = new awc(h01Var);
        b = awcVar2;
        final byte b2 = 0;
        ConnectionsManager.getInstance(i).sendRequest(new TLMethod_bots_getAdminedBots(), new RequestDelegate() { // from class: vvc
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b3 = b2;
                final int i2 = i;
                final awc awcVar3 = awcVar2;
                switch (b3) {
                    case 0:
                        final byte b4 = 0;
                        cn.g3(new Runnable() { // from class: xvc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b4;
                                int i3 = i2;
                                awc awcVar4 = awcVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b5) {
                                    case 0:
                                        ArrayList arrayList = awcVar4.b;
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
                                            cq7.w1(i3).p4(arrayList, false);
                                            wbc wbcVar = awcVar4.d;
                                            if (wbcVar != null) {
                                                wbcVar.run();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ArrayList arrayList3 = awcVar4.c;
                                        if (tLObject2 instanceof TLRPC.messages_Chats) {
                                            arrayList3.addAll(((TLRPC.messages_Chats) tLObject2).chats);
                                            cq7.w1(i3).i4(arrayList3, false);
                                            wbc wbcVar2 = awcVar4.d;
                                            if (wbcVar2 != null) {
                                                wbcVar2.run();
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
                        cn.g3(new Runnable() { // from class: xvc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b5;
                                int i3 = i2;
                                awc awcVar4 = awcVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b52) {
                                    case 0:
                                        ArrayList arrayList = awcVar4.b;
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
                                            cq7.w1(i3).p4(arrayList, false);
                                            wbc wbcVar = awcVar4.d;
                                            if (wbcVar != null) {
                                                wbcVar.run();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ArrayList arrayList3 = awcVar4.c;
                                        if (tLObject2 instanceof TLRPC.messages_Chats) {
                                            arrayList3.addAll(((TLRPC.messages_Chats) tLObject2).chats);
                                            cq7.w1(i3).i4(arrayList3, false);
                                            wbc wbcVar2 = awcVar4.d;
                                            if (wbcVar2 != null) {
                                                wbcVar2.run();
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
        ConnectionsManager.getInstance(i).sendRequest(new TLMethod_channels_getAdminedPublicChannels(), new RequestDelegate() { // from class: vvc
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b32 = b3;
                final int i2 = i;
                final awc awcVar3 = awcVar2;
                switch (b32) {
                    case 0:
                        final byte b4 = 0;
                        cn.g3(new Runnable() { // from class: xvc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b4;
                                int i3 = i2;
                                awc awcVar4 = awcVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b52) {
                                    case 0:
                                        ArrayList arrayList = awcVar4.b;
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
                                            cq7.w1(i3).p4(arrayList, false);
                                            wbc wbcVar = awcVar4.d;
                                            if (wbcVar != null) {
                                                wbcVar.run();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ArrayList arrayList3 = awcVar4.c;
                                        if (tLObject2 instanceof TLRPC.messages_Chats) {
                                            arrayList3.addAll(((TLRPC.messages_Chats) tLObject2).chats);
                                            cq7.w1(i3).i4(arrayList3, false);
                                            wbc wbcVar2 = awcVar4.d;
                                            if (wbcVar2 != null) {
                                                wbcVar2.run();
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
                        cn.g3(new Runnable() { // from class: xvc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b5;
                                int i3 = i2;
                                awc awcVar4 = awcVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b52) {
                                    case 0:
                                        ArrayList arrayList = awcVar4.b;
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
                                            cq7.w1(i3).p4(arrayList, false);
                                            wbc wbcVar = awcVar4.d;
                                            if (wbcVar != null) {
                                                wbcVar.run();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ArrayList arrayList3 = awcVar4.c;
                                        if (tLObject2 instanceof TLRPC.messages_Chats) {
                                            arrayList3.addAll(((TLRPC.messages_Chats) tLObject2).chats);
                                            cq7.w1(i3).i4(arrayList3, false);
                                            wbc wbcVar2 = awcVar4.d;
                                            if (wbcVar2 != null) {
                                                wbcVar2.run();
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
        return awcVar2;
    }

    public static String e(TLObject tLObject) {
        return tLObject instanceof TLRPC.User ? lvc.r((TLRPC.User) tLObject) : tLObject instanceof TLRPC.Chat ? ((TLRPC.Chat) tLObject).title : uo6.M0(2131750396, null);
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

    public static void g(Activity activity, int i, a05 a05Var, String str, TL_fragment.TL_collectibleInfo tL_collectibleInfo, z6c z6cVar) {
        WeakReference weakReference = e;
        dwc dwcVar = weakReference == null ? null : (dwc) weakReference.get();
        if (dwcVar != null && dwcVar.c == a05Var && dwcVar.l) {
            return;
        }
        awc d2 = d(i, a05Var);
        dwc dwcVar2 = new dwc(activity, i, a05Var, str, tL_collectibleInfo, z6cVar);
        dwcVar2.a(d2);
        d2.d = new wbc((Object) dwcVar2, (Object) d2, (byte) 26);
        e = new WeakReference(dwcVar2);
        ewc ewcVar = new ewc(dwcVar2);
        dwcVar2.n = new wbc((Object) dwcVar2, (Object) ewcVar, (byte) 27);
        dwcVar2.m = new wvc(ewcVar, (byte) 0);
        dwcVar2.l = true;
        ewcVar.setOnDismissListener(new fq8(dwcVar2, (byte) 15));
        dwcVar2.o = new b61(ewcVar.c, dwcVar2.f);
        ewcVar.show();
    }

    public static String h(int i, TLObject tLObject) {
        if (tLObject == null) {
            return uo6.M0(2131750392, null);
        }
        if ((tLObject instanceof TLRPC.User) && ((TLRPC.User) tLObject).id == yuc.h(i).e()) {
            return uo6.M0(2131750393, null);
        }
        return "**" + e(tLObject) + "**";
    }

    public static void i(int i, a05 a05Var, String str, long j, String str2) {
        if (!a05Var.L) {
            a05Var.k1.assigned_to = cq7.w1(i).C1(j);
            a05Var.k1 = a05Var.k1;
            a05Var.l1.run();
            c0 c0Var = new c0(a05Var, i, (byte) 1);
            TLMethod_fragment_getCollectibleInfo tLMethod_fragment_getCollectibleInfo = new TLMethod_fragment_getCollectibleInfo();
            TL_fragment.TL_inputCollectibleUsername tL_inputCollectibleUsername = new TL_fragment.TL_inputCollectibleUsername();
            tL_inputCollectibleUsername.username = str;
            tLMethod_fragment_getCollectibleInfo.collectible = tL_inputCollectibleUsername;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_fragment_getCollectibleInfo, new hd5(c0Var, (byte) 2));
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
    public static void j(b61 b61Var, String str) {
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
                        M0 = uo6.M0(2131742566, null);
                        break;
                    case 1:
                        M0 = uo6.M0(2131749492, null);
                        break;
                    case 2:
                    case 3:
                        M0 = uo6.M0(2131749493, null);
                        break;
                    case 4:
                        M0 = uo6.M0(2131749488, null);
                        break;
                    case 5:
                        M0 = uo6.M0(2131750411, null);
                        break;
                    case 6:
                        M0 = uo6.M0(2131750412, null);
                        break;
                    case 7:
                        M0 = uo6.M0(2131743122, null);
                        break;
                    case '\b':
                        M0 = uo6.M0(2131750410, null);
                        break;
                    default:
                        M0 = b61.W(str);
                        break;
                }
            } else {
                M0 = uo6.a0(null, null, 2131750604, uo6.z(Utilities.z(str).intValue()));
            }
        } else {
            M0 = uo6.M0(2131743328, null);
        }
        b61Var.t(M0, null).j();
    }

    public static b61 k() {
        WeakReference weakReference = e;
        dwc dwcVar = weakReference == null ? null : (dwc) weakReference.get();
        if (dwcVar != null && dwcVar.l) {
            return dwcVar.o;
        }
        WeakReference weakReference2 = c;
        h01 h01Var = weakReference2 != null ? (h01) weakReference2.get() : null;
        return (h01Var == null || !h01Var.isShowing() || h01Var.L) ? b61.Y() : new b61(h01Var.c, h01Var.K0);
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

    public static qr2 m(Context context, z6c z6cVar) {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{d7c.u0(d7c.E7, z6cVar), d7c.u0(d7c.F7, z6cVar)});
        gradientDrawable.setShape(1);
        qr2 qr2Var = new qr2(gradientDrawable, context.getResources().getDrawable(R.drawable.filled_wallet).mutate());
        int M = cn.M(24.0f);
        int M2 = cn.M(24.0f);
        qr2Var.e = M;
        qr2Var.f = M2;
        return qr2Var;
    }
}
