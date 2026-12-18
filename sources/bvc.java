// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class bvc {
    public static final Pattern a = Pattern.compile("@([a-zA-Z0-9_]{4,32})");

    public static void a(yuc yucVar, ArrayList arrayList, int i, ArrayList arrayList2, String str) {
        String M0;
        if (arrayList2.isEmpty()) {
            return;
        }
        arrayList.add(zqc.F(cm.M(14.0f)));
        arrayList.add(zqc.v(on6.M0(i, null)));
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            int i3 = chat.participants_count;
            if (i3 > 0) {
                M0 = on6.H(',', str, i3);
            } else {
                M0 = on6.M0(dg2.V(chat) ? 2131752282 : 2131748320, null);
            }
            arrayList.add(xuc.i(chat, chat.title, M0, yucVar.j == (-chat.id)));
        }
    }

    public static void b(yuc yucVar, zqc zqcVar) {
        String a0;
        String str;
        if (zqcVar == null || !zqcVar.J(xuc.class) || zqcVar.e) {
            return;
        }
        Object obj = zqcVar.H;
        if (obj == null) {
            if (!c.D(yucVar.b).P()) {
                h(yucVar.m, "WALLET_UNAVAILABLE");
                return;
            }
            TL_fragment.TL_assignUsername tL_assignUsername = new TL_fragment.TL_assignUsername();
            tL_assignUsername.username = yucVar.d;
            ConnectionsManager.getInstance(yucVar.b).sendRequest(tL_assignUsername, new u2a(yucVar, (byte) 25));
            return;
        }
        TLObject tLObject = (TLObject) obj;
        int i = yucVar.b;
        ep7 s1 = ep7.s1(i);
        long j = yucVar.j;
        TLObject X1 = j == 0 ? null : j > 0 ? s1.X1(Long.valueOf(j)) : s1.M0(Long.valueOf(-j));
        String str2 = "@" + yucVar.d;
        if (X1 == null) {
            str = on6.M0(2131750467, null);
            a0 = on6.a0(null, null, 2131750468, str2, g(i, tLObject));
        } else {
            String M0 = on6.M0(2131750446, null);
            a0 = on6.a0(null, null, 2131750447, str2, g(i, X1), g(i, tLObject));
            str = M0;
        }
        c(yucVar, tLObject, str, a0, new nic((Object) yucVar, (Object) tLObject, (byte) 20));
    }

    public static void c(yuc yucVar, TLObject tLObject, String str, String str2, Runnable runnable) {
        Context context = yucVar.a;
        f6c f6cVar = yucVar.f;
        d79 d79Var = new d79(context, (byte) 21);
        d79Var.setClipChildren(false);
        TLRPC.TL_shareThemeBackdropOption tL_shareThemeBackdropOption = yucVar.e.backdrop;
        int[] c = tL_shareThemeBackdropOption == null ? cz4.c(0) : new int[]{tL_shareThemeBackdropOption.center_color | (-16777216), tL_shareThemeBackdropOption.edge_color | (-16777216), tL_shareThemeBackdropOption.pattern_color | (-16777216), tL_shareThemeBackdropOption.text_color | (-16777216)};
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{c[0], c[1]});
        gradientDrawable.setShape(1);
        TextView textView = new TextView(context);
        textView.setText("@");
        textView.setTextColor(-1);
        textView.setTypeface(cm.q1("fonts/username.ttf"));
        textView.setTextSize(1, 28.6f);
        textView.setGravity(17);
        textView.setPadding(0, 0, 0, cm.M(4.0f));
        textView.setBackground(gradientDrawable);
        d79Var.addView(textView, zdf.d(56, 56.0f, 49, -48.0f, 24.0f, 0.0f, -3.67f));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImageResource(R.drawable.msg_arrowright);
        imageView.setColorFilter(new PorterDuffColorFilter(j6c.p1(0.5f, j6c.u0(j6c.s6, f6cVar)), PorterDuff.Mode.SRC_IN));
        d79Var.addView(imageView, zdf.d(28, 28.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
        xf0 xf0Var = new xf0(context);
        xf0Var.setRoundRadius(cm.M(28.0f));
        if (tLObject == null) {
            xf0Var.setImageDrawable(k(context, f6cVar));
        } else {
            ld0 ld0Var = new ld0((f6c) null);
            ld0Var.o(tLObject);
            xf0Var.g(tLObject, ld0Var);
        }
        d79Var.addView(xf0Var, zdf.d(56, 56.0f, 49, 48.0f, 24.0f, 0.0f, -3.67f));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context);
        ee eeVar = alertDialog$Builder.a;
        eeVar.P0 = -1.0f;
        eeVar.Z = d79Var;
        eeVar.V = str;
        eeVar.X = cm.V2(str2);
        alertDialog$Builder.j(on6.M0(2131746351, null), new pe(runnable, (byte) 16));
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        r04 r04Var = alertDialog$Builder.o().n;
        if (r04Var == null || !(r04Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ((ViewGroup.MarginLayoutParams) r04Var.getLayoutParams()).topMargin -= cm.M(2.33f);
        r04Var.requestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void d(yuc yucVar, ArrayList arrayList) {
        SpannableStringBuilder spannableStringBuilder;
        int i = yucVar.b;
        ArrayList arrayList2 = yucVar.i;
        TL_fragment.TL_collectibleInfo tL_collectibleInfo = yucVar.e;
        TLRPC.User f = ztc.h(i).f();
        String r = muc.r(f);
        String M0 = on6.M0(2131750444, null);
        long j = yucVar.j;
        arrayList.add(xuc.i(f, r, M0, j == f.id));
        TLRPC.User user = yucVar.k;
        if (user != null) {
            arrayList.add(xuc.i(user, muc.r(user), null, true));
        }
        boolean z = tL_collectibleInfo.is_assigned_to_my_wallet;
        if (!z) {
            String y = c.D(yucVar.b).y();
            if (y == null) {
                y = tL_collectibleInfo.owner_address;
            }
            if (y != null && y.length() >= 20) {
                spannableStringBuilder = y65.W0(j6c.u0(j6c.s6, yucVar.f), y);
                arrayList.add(xuc.i(null, on6.M0(2131750443, null), spannableStringBuilder, z));
                a(yucVar, arrayList, 2131750759, yucVar.g, "Subscribers");
                a(yucVar, arrayList, 2131750733, yucVar.h, "Members");
                if (!arrayList2.isEmpty()) {
                    arrayList.add(zqc.F(cm.M(14.0f)));
                    arrayList.add(zqc.v(on6.M0(2131750760, null)));
                    int size = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList2.get(i2);
                        i2++;
                        TLRPC.User user2 = (TLRPC.User) obj;
                        arrayList.add(xuc.i(user2, muc.r(user2), on6.M0(2131750445, null), j == user2.id));
                    }
                }
                arrayList.add(zqc.F(cm.M(14.0f)));
            }
        }
        spannableStringBuilder = null;
        arrayList.add(xuc.i(null, on6.M0(2131750443, null), spannableStringBuilder, z));
        a(yucVar, arrayList, 2131750759, yucVar.g, "Subscribers");
        a(yucVar, arrayList, 2131750733, yucVar.h, "Members");
        if (!arrayList2.isEmpty()) {
        }
        arrayList.add(zqc.F(cm.M(14.0f)));
    }

    public static TL_wallet.nftItem e(int i, String str) {
        c D = c.D(i);
        if (TextUtils.isEmpty(str) || !D.P()) {
            return null;
        }
        ArrayList arrayList = D.B().a;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            TL_wallet.nftItem nftitem = (TL_wallet.nftItem) obj;
            if (str.equalsIgnoreCase(j(nftitem))) {
                return nftitem;
            }
        }
        return null;
    }

    public static void f(Context context, int i, jz0 jz0Var, String str, TL_fragment.TL_collectibleInfo tL_collectibleInfo, f6c f6cVar) {
        if (tL_collectibleInfo.bot_allowed) {
            ConnectionsManager.getInstance(i).sendRequest(new TL_bots.getAdminedBots(), new qu(context, jz0Var, str, i, tL_collectibleInfo, f6cVar, (byte) 6));
        } else {
            i(new yuc(context, i, jz0Var, str, tL_collectibleInfo, new ArrayList(), f6cVar));
        }
    }

    public static String g(int i, TLObject tLObject) {
        if (tLObject == null) {
            return on6.M0(2131750439, null);
        }
        boolean z = tLObject instanceof TLRPC.User;
        if (z && ((TLRPC.User) tLObject).id == ztc.h(i).e()) {
            return on6.M0(2131750440, null);
        }
        return y40.k(new StringBuilder("**"), z ? muc.r((TLRPC.User) tLObject) : tLObject instanceof TLRPC.Chat ? ((TLRPC.Chat) tLObject).title : on6.M0(2131750443, null), "**");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0096, code lost:
    
        if (r6.equals("WALLET_UNLOCK_FAILED") == false) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void h(d51 d51Var, String str) {
        if (c.N(str)) {
            return;
        }
        if (str != null) {
            char c = 0;
            if (!str.startsWith("FLOOD_WAIT_")) {
                switch (str.hashCode()) {
                    case -783781934:
                        break;
                    case -530436904:
                        if (str.equals("WALLET_SEND_UNCERTAIN")) {
                            c = 1;
                            break;
                        }
                        c = 65535;
                        break;
                    case -351457906:
                        if (str.equals("WALLET_SEND_FAILED")) {
                            c = 2;
                            break;
                        }
                        c = 65535;
                        break;
                    case 86960902:
                        if (str.equals("WALLET_TRANSFER_SEND_FAILED")) {
                            c = 3;
                            break;
                        }
                        c = 65535;
                        break;
                    case 239979146:
                        if (str.equals("WALLET_UNSUPPORTED_SEND_MODE")) {
                            c = 4;
                            break;
                        }
                        c = 65535;
                        break;
                    case 319640795:
                        if (str.equals("ASSIGN_OWNER_INVALID")) {
                            c = 5;
                            break;
                        }
                        c = 65535;
                        break;
                    case 880334963:
                        if (str.equals("COLLECTIBLE_NFT_NOT_OWNED")) {
                            c = 6;
                            break;
                        }
                        c = 65535;
                        break;
                    case 1119911759:
                        if (str.equals("USERNAMES_ACTIVE_TOO_MUCH")) {
                            c = 7;
                            break;
                        }
                        c = 65535;
                        break;
                    case 1149363434:
                        if (str.equals("WALLET_UNAVAILABLE")) {
                            c = '\b';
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
                        str = on6.M0(2131742639, null);
                        break;
                    case 1:
                        str = on6.M0(2131749535, null);
                        break;
                    case 2:
                    case 3:
                        str = on6.M0(2131749536, null);
                        break;
                    case 4:
                        str = on6.M0(2131749531, null);
                        break;
                    case 5:
                        str = on6.M0(2131750458, null);
                        break;
                    case 6:
                        str = on6.M0(2131750459, null);
                        break;
                    case 7:
                        str = on6.M0(2131743195, null);
                        break;
                    case '\b':
                        str = on6.M0(2131750457, null);
                        break;
                }
            } else {
                str = on6.a0(null, null, 2131750640, on6.z(Utilities.z(str).intValue()));
            }
        } else {
            str = on6.M0(2131743401, null);
        }
        d51Var.t(str, null).j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void i(yuc yucVar) {
        f6c f6cVar = yucVar.f;
        Context context = yucVar.a;
        if (!yucVar.g.isEmpty() || !yucVar.h.isEmpty() || !yucVar.i.isEmpty()) {
            e S = LaunchActivity.S();
            if (S == null) {
                return;
            }
            zuc zucVar = new zuc(yucVar);
            yucVar.l = new noc(zucVar, (byte) 9);
            yucVar.m = d51.b0(zucVar);
            yucVar.c.dismiss();
            S.presentFragment(zucVar);
            return;
        }
        pd4 pd4Var = new pd4(f6cVar, context, false);
        pd4Var.S1 = yucVar;
        pd4Var.E1 = false;
        pd4Var.D1 = cm.M(12.0f);
        pd4Var.n1.setTitle(on6.M0(2131750466, null));
        pd4Var.o0(j6c.U6);
        int i = pd4Var.v0;
        int M = cm.M(64.0f) + cm.n;
        bn9 bn9Var = pd4Var.m1;
        bn9Var.setPadding(i, 0, i, M);
        bn9Var.y1();
        bn9Var.setClipToPadding(false);
        bn9Var.setOnItemClickListener(new k0(pd4Var, yucVar, (byte) 24));
        f71 f71Var = new f71(pd4Var.K0, context, true);
        f71Var.setText(on6.M0(2131752000, null));
        f71Var.f();
        f71Var.setOnClickListener(new avc(pd4Var, 0 == true ? 1 : 0));
        pd4Var.b.addView(f71Var, zdf.f(48.0f, -1, 80, cm.M(12.0f) + pd4Var.v0, 0, cm.M(12.0f) + pd4Var.v0, cm.M(12.0f) + cm.n));
        ((ksc) pd4Var.T1).O(false);
        yucVar.l = new noc(pd4Var, (byte) 8);
        yucVar.m = new d51(pd4Var.c, f6cVar);
        pd4Var.show();
    }

    public static String j(TL_wallet.nftItem nftitem) {
        if (nftitem != null && nftitem.gift == null && !TextUtils.isEmpty(nftitem.name)) {
            Matcher matcher = a.matcher(nftitem.name.trim());
            if (matcher.matches()) {
                return matcher.group(1);
            }
        }
        return null;
    }

    public static pq2 k(Context context, f6c f6cVar) {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{j6c.u0(j6c.E7, f6cVar), j6c.u0(j6c.F7, f6cVar)});
        gradientDrawable.setShape(1);
        pq2 pq2Var = new pq2(gradientDrawable, context.getResources().getDrawable(R.drawable.filled_wallet).mutate());
        int M = cm.M(24.0f);
        int M2 = cm.M(24.0f);
        pq2Var.e = M;
        pq2Var.f = M2;
        return pq2Var;
    }
}
