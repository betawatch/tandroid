package org.telegram.ui;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.ActionBarLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class PremiumPreviewFragment extends org.telegram.ui.ActionBar.e implements fq7 {
    public final kr3 A0;
    public final bn0 B0;
    public final bn0 C0;
    public wc0 D0;
    public final ArrayList E0;
    public final RectF F0;
    public Drawable G0;
    public int H;
    public int H0;
    public int I;
    public int J;
    public int K;
    public int L;
    public Drawable M;
    public FrameLayout N;
    public FrameLayout O;
    public hn8 P;
    public io8 Q;
    public int R;
    public int S;
    public qe4 T;
    public final Paint U;
    public LinearGradient V;
    public final Matrix W;
    public final Paint X;
    public yn8 Y;
    public ita Z;
    public a89 a;
    public boolean a0;
    public final ArrayList b;
    public int b0;
    public final ArrayList c;
    public int c0;
    public final ArrayList d;
    public boolean d0;
    public int e;
    public boolean e0;
    public ao8 f;
    public float f0;
    public int g0;
    public int h;
    public un8 h0;
    public xm8 i0;
    public float j0;
    public final boolean k0;
    public final boolean l0;
    public final String m0;
    public boolean n;
    public boolean n0;
    public final Bitmap o0;
    public final Canvas p0;
    public final jn8 q0;
    public int r;
    public final jn8 r0;
    public int s;
    public wr5 s0;
    int showAdsRow;
    public boolean t0;
    public float u0;
    public g94 v0;
    public int w;
    public int w0;
    public int x;
    public int x0;
    public int y;
    public vn8 y0;
    public in0 z0;

    /* JADX WARN: Multi-variable type inference failed */
    public PremiumPreviewFragment(int i, String str) {
        super(null);
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = new ArrayList();
        boolean z = false;
        this.e = 0;
        this.U = new Paint(1);
        this.W = new Matrix();
        this.X = new Paint(1);
        Bitmap createBitmap = Bitmap.createBitmap(100, 100, Bitmap.Config.ARGB_8888);
        this.o0 = createBitmap;
        this.p0 = new Canvas(createBitmap);
        this.q0 = new jn8(eve.yk, eve.zk, eve.Ak, eve.Bk, null);
        this.s0 = wr5.e;
        jn8 jn8Var = new jn8(eve.uk, eve.vk, -1, -1, null);
        this.r0 = jn8Var;
        jn8Var.m = true;
        jn8Var.o = 0.0f;
        jn8Var.p = 0.0f;
        jn8Var.q = 1.0f;
        jn8Var.b = 0.0f;
        jn8Var.c = 0.0f;
        ArrayList arrayList = new ArrayList();
        this.E0 = arrayList;
        RectF rectF = new RectF();
        this.F0 = rectF;
        arrayList.add(rectF);
        this.k0 = i;
        if (!eve.I.o() && i == 1) {
            z = true;
        }
        this.l0 = z;
        this.m0 = str;
        cu3 cu3Var = new cu3(this);
        if (Build.VERSION.SDK_INT >= 31) {
            kr3 kr3Var = new kr3(true);
            this.A0 = kr3Var;
            o25 o25Var = new o25(null);
            o25Var.d = kr3Var;
            o25Var.e = -3;
            o25Var.f = cu3Var;
            this.B0 = new bn0(o25Var, o25Var, o25Var);
        } else {
            this.A0 = null;
            this.B0 = new bn0(cu3Var, cu3Var, cu3Var);
        }
        this.C0 = new bn0(cu3Var, cu3Var, cu3Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String A0(int i, ao8 ao8Var) {
        String str;
        String e;
        boolean z = i21.a;
        int i2 = 2131743780;
        if (ao8Var != null) {
            if (!i21.b()) {
                ao8Var.a();
                if (ao8Var.g == null) {
                    return md6.M0(2131748415, null);
                }
            }
            boolean p = yhf.h(i).p();
            int i3 = ao8Var.a.months;
            boolean z2 = i3 > 12 && i3 % 12 == 0;
            boolean z3 = i3 == 12;
            String f = z3 ? ao8Var.f() : ao8Var.e();
            if (p) {
                i2 = z3 ? 2131743158 : 2131743159;
            } else {
                if (z3) {
                    if (rd7.w1(i).r4.m3.f) {
                        f = ao8Var.e();
                    } else {
                        f = ao8Var.d();
                    }
                } else if (!z2) {
                    f = ao8Var.e();
                } else {
                    if (!rd7.w1(i).r4.m3.f) {
                        return md6.a0(null, null, 2131743781, ao8Var.d(), md6.G(ao8Var.a.months / 12, "Years", new Object[0]));
                    }
                    f = ao8Var.e();
                }
                i2 = 2131743786;
            }
            return md6.a0(null, null, i2, f);
        }
        if (i21.b()) {
            kkd kkdVar = ut6.e0(i).H;
            if (kkdVar == null) {
                return md6.M0(2131743785, null);
            }
            ArrayList<apc> arrayList = kkdVar.period_options;
            int size = arrayList.size();
            int i4 = 0;
            apc apcVar = null;
            while (true) {
                if (i4 >= size) {
                    break;
                }
                apc apcVar2 = arrayList.get(i4);
                i4++;
                apc apcVar3 = apcVar2;
                int i5 = apcVar3.months;
                if (i5 == 12) {
                    apcVar = apcVar3;
                    break;
                }
                if (apcVar == null && i5 == 1) {
                    apcVar = apcVar3;
                }
            }
            if (apcVar == null) {
                return md6.M0(2131743785, null);
            }
            if (apcVar.months != 12) {
                e = vj0.h().e(apcVar.amount, apcVar.currency);
            } else {
                if (!rd7.w1(i).r4.m3.f) {
                    e = vj0.h().e(apcVar.amount, apcVar.currency);
                    return md6.a0(null, null, i2, e);
                }
                e = vj0.h().e(apcVar.amount / 12, apcVar.currency);
            }
            i2 = 2131743786;
            return md6.a0(null, null, i2, e);
        }
        wq8 wq8Var = vj0.l;
        if (wq8Var != null) {
            ArrayList arrayList2 = wq8Var.h;
            if (!arrayList2.isEmpty()) {
                ArrayList arrayList3 = ((vq8) arrayList2.get(0)).b.a;
                int size2 = arrayList3.size();
                int i6 = 0;
                str = null;
                while (true) {
                    if (i6 >= size2) {
                        break;
                    }
                    Object obj = arrayList3.get(i6);
                    i6++;
                    uq8 uq8Var = (uq8) obj;
                    if (uq8Var.d.equals("P1M")) {
                        str = uq8Var.a;
                    } else if (uq8Var.d.equals("P1Y")) {
                        if (rd7.w1(i).r4.m3.f) {
                            vj0.h();
                            str = vj0.f(uq8Var.b / 12, uq8Var.c, 6, false);
                        } else {
                            vj0.h();
                            str = vj0.f(uq8Var.b, uq8Var.c, 6, false);
                        }
                    }
                }
                i2 = 2131743786;
                return str != null ? md6.M0(2131748415, null) : md6.a0(null, null, i2, str);
            }
        }
        str = null;
        i2 = 2131743786;
        if (str != null) {
        }
    }

    public static void C0() {
        g7e g7eVar = new g7e();
        vxb vxbVar = new vxb();
        vxbVar.time = ConnectionsManager.getInstance(yhf.w0).getCurrentTime();
        vxbVar.type = "premium.promo_screen_accept";
        vxbVar.data = new h7c();
        g7eVar.events.add(vxbVar);
        ConnectionsManager.getInstance(yhf.w0).sendRequest(g7eVar, new gf1((byte) 2));
    }

    public static void D0(int i, int i2) {
        g7e g7eVar = new g7e();
        vxb vxbVar = new vxb();
        vxbVar.time = ConnectionsManager.getInstance(i).getCurrentTime();
        vxbVar.type = "premium.promo_screen_tap";
        j7c j7cVar = new j7c();
        vxbVar.data = j7cVar;
        d7c d7cVar = new d7c();
        String x0 = x0(i2);
        if (x0 != null) {
            k7c k7cVar = new k7c();
            k7cVar.value = x0;
            d7cVar.value = k7cVar;
        } else {
            d7cVar.value = new h7c();
        }
        d7cVar.key = "item";
        j7cVar.value.add(d7cVar);
        g7eVar.events.add(vxbVar);
        ConnectionsManager.getInstance(i).sendRequest(g7eVar, new gf1((byte) 2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void E0(String str) {
        h7c h7cVar;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(yhf.w0);
        g7e g7eVar = new g7e();
        vxb vxbVar = new vxb();
        vxbVar.time = connectionsManager.getCurrentTime();
        vxbVar.type = "premium.promo_screen_show";
        j7c j7cVar = new j7c();
        vxbVar.data = j7cVar;
        d7c d7cVar = new d7c();
        if (str != null) {
            k7c k7cVar = new k7c();
            k7cVar.value = str;
            h7cVar = k7cVar;
        } else {
            h7cVar = new h7c();
        }
        d7cVar.key = "source";
        d7cVar.value = h7cVar;
        j7cVar.value.add(d7cVar);
        g7eVar.events.add(vxbVar);
        connectionsManager.sendRequest(g7eVar, new gf1((byte) 2));
    }

    public static void w0(org.telegram.ui.ActionBar.e eVar, ao8 ao8Var, String str, vsg vsgVar) {
        apc apcVar;
        String str2;
        kkd kkdVar;
        boolean z = i21.a;
        int currentAccount = eVar == null ? yhf.w0 : eVar.getCurrentAccount();
        if (rd7.w1(currentAccount).B2()) {
            kzg.b(currentAccount);
            return;
        }
        if (ao8Var == null && (kkdVar = ut6.e0(currentAccount).H) != null) {
            ArrayList<apc> arrayList = kkdVar.period_options;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                apc apcVar2 = arrayList.get(i);
                i++;
                apc apcVar3 = apcVar2;
                int i2 = apcVar3.months;
                if (i2 == 1) {
                    ao8Var = new ao8(apcVar3);
                } else if (i2 == 12) {
                    ao8Var = new ao8(apcVar3);
                    break;
                }
            }
        }
        ao8 ao8Var2 = ao8Var;
        C0();
        if (!i21.b()) {
            wq8 wq8Var = vj0.l;
            if (wq8Var == null || wq8Var.h.isEmpty()) {
                return;
            }
            if (ao8Var2.f == null) {
                ao8Var2.f = vj0.l;
            }
            ao8Var2.a();
            if (ao8Var2.g == null) {
                return;
            }
            vj0.h().p("subs", new po((Object) eVar, currentAccount, (Object) vsgVar, (Object) ao8Var2, (byte) 8));
            return;
        }
        Activity parentActivity = eVar != null ? eVar.getParentActivity() : LaunchActivity.N1;
        if (parentActivity instanceof LaunchActivity) {
            LaunchActivity launchActivity = (LaunchActivity) parentActivity;
            if (ao8Var2 != null && (apcVar = ao8Var2.a) != null && (str2 = apcVar.bot_url) != null) {
                Uri parse = Uri.parse(str2);
                if (parse.getHost().equals("t.me") && !parse.getPath().startsWith("/$") && !parse.getPath().startsWith("/invoice/")) {
                    launchActivity.a1 = true;
                }
                i4h.u(launchActivity, ao8Var2.a.bot_url);
                return;
            }
            rd7 w1 = rd7.w1(currentAccount);
            if (TextUtils.isEmpty((String) w1.r4.W0.g)) {
                if (TextUtils.isEmpty((String) w1.r4.Y0.g)) {
                    return;
                }
                launchActivity.g0(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/$" + ((String) w1.r4.Y0.g))), null);
                return;
            }
            launchActivity.a1 = true;
            launchActivity.g0(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/" + ((String) w1.r4.W0.g) + "?start=" + str)), null);
        }
    }

    public static String x0(int i) {
        switch (i) {
            case 0:
                return "double_limits";
            case 1:
                return "more_upload";
            case 2:
                return "faster_download";
            case 3:
                return "no_ads";
            case 4:
                return "infinite_reactions";
            case 5:
                return "premium_stickers";
            case 6:
                return "profile_badge";
            case 7:
                return "animated_userpics";
            case 8:
                return "voice_to_text";
            case 9:
                return "advanced_chat_management";
            case 10:
                return "app_icons";
            case 11:
                return "animated_emoji";
            case 12:
                return "emoji_status";
            case 13:
                return "translations";
            case 14:
                return "stories";
            case 15:
                return "stories__stealth_mode";
            case 16:
                return "stories__permanent_views_history";
            case 17:
                return "stories__expiration_durations";
            case 18:
                return "stories__save_stories_to_gallery";
            case 19:
                return "stories__links_and_formatting";
            case 20:
                return "stories__priority_order";
            case 21:
                return "stories__caption";
            case 22:
                return "wallpapers";
            case 23:
                return "peer_colors";
            case 24:
                return "saved_tags";
            case 25:
                return "stories__quality";
            case 26:
                return "last_seen";
            case 27:
                return "message_privacy";
            case 28:
                return "business";
            case 29:
                return "business_location";
            case jq7.S /* 30 */:
                return "business_hours";
            case 31:
                return "quick_replies";
            case 32:
                return "greeting_message";
            case 33:
                return "away_message";
            case 34:
                return "business_bots";
            case 35:
                return "folder_tags";
            case 36:
                return "business_intro";
            case 37:
                return "business_links";
            case 38:
                return "effects";
            case 39:
                return "todo";
            case 40:
                return "gifts";
            case 41:
                return "pm_noforwards";
            case 42:
                return "ai_compose";
            case 43:
                return "rich_formatting";
            default:
                return null;
        }
    }

    public static void y0(int i, ArrayList arrayList, boolean z) {
        rd7 w1 = rd7.w1(i);
        SparseIntArray sparseIntArray = w1.K0;
        if (z) {
            arrayList.add(new zn8(12, R.drawable.filled_premium_status2, md6.M0(2131746549, null), md6.M0(2131746548, null)));
            arrayList.add(new zn8(35, R.drawable.premium_tags, md6.M0(2131746535, null), md6.M0(2131746534, null)));
            arrayList.add(new zn8(14, R.drawable.filled_premium_camera, md6.M0(2131746547, null), md6.M0(2131746546, null)));
        } else {
            arrayList.add(new zn8(29, R.drawable.filled_location, md6.M0(2131746586, null), md6.M0(2131746585, null)));
            arrayList.add(new zn8(30, R.drawable.filled_premium_hours, md6.M0(2131746584, null), md6.M0(2131746583, null)));
            arrayList.add(new zn8(31, R.drawable.filled_open_message, md6.M0(2131746582, null), md6.M0(2131746581, null)));
            arrayList.add(new zn8(32, R.drawable.premium_status, md6.M0(2131746590, null), md6.M0(2131746589, null)));
            arrayList.add(new zn8(33, R.drawable.filled_premium_away, md6.M0(2131746597, null), md6.M0(2131746596, null)));
            arrayList.add(new zn8(34, R.drawable.filled_premium_bots, md6.M0(2131746592, null), md6.M0(2131746591, null)));
            arrayList.add(new zn8(37, R.drawable.filled_premium_chatlink, md6.M0(2131746595, null), md6.M0(2131746594, null)));
            arrayList.add(new zn8(36, R.drawable.filled_premium_intro, md6.M0(2131746588, null), md6.M0(2131746587, null)));
        }
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((zn8) arrayList.get(i2)).a, -1) == -1) {
                    boolean z2 = i21.a;
                }
            }
        }
        Collections.sort(arrayList, new n97(w1, (byte) 3));
    }

    public static void z0(int i, ArrayList arrayList) {
        rd7 w1 = rd7.w1(i);
        String M0 = md6.M0(2131746531, null);
        us usVar = w1.r4;
        byte b = 4;
        arrayList.add(new zn8(0, R.drawable.msg_premium_limits, M0, md6.a0(null, null, 2131746530, Integer.valueOf(usVar.E3.f()), Integer.valueOf(usVar.s1.f()), Integer.valueOf(usVar.w1.f()), Integer.valueOf(usVar.x1.f()), 4)));
        arrayList.add(new zn8(14, R.drawable.msg_filled_stories, md6.M0(2131746507, null), md6.a0(null, null, 2131746506, new Object[0])));
        arrayList.add(new zn8(1, R.drawable.msg_premium_uploads, md6.M0(2131746497, null), md6.M0(2131746496, null)));
        arrayList.add(new zn8(2, R.drawable.msg_premium_speed, md6.M0(2131746545, null), md6.M0(2131746544, null)));
        arrayList.add(new zn8(8, R.drawable.msg_premium_voice, md6.M0(2131746495, null), md6.M0(2131746494, null)));
        arrayList.add(new zn8(3, R.drawable.msg_premium_ads, md6.M0(2131746525, null), md6.M0(2131746524, null)));
        arrayList.add(new zn8(4, R.drawable.msg_premium_reactions, md6.M0(2131746515, null), md6.M0(2131746514, null)));
        arrayList.add(new zn8(5, R.drawable.msg_premium_stickers, md6.M0(2131746509, null), md6.M0(2131746508, null)));
        arrayList.add(new zn8(11, R.drawable.msg_premium_emoji, md6.M0(2131746540, null), md6.M0(2131746539, null)));
        arrayList.add(new zn8(9, R.drawable.menu_premium_tools, md6.M0(2131746558, null), md6.M0(2131746557, null)));
        arrayList.add(new zn8(6, R.drawable.msg_premium_badge, md6.M0(2131746520, null), md6.M0(2131746519, null)));
        arrayList.add(new zn8(27, R.drawable.filled_messages_paid, md6.M0(2131746522, null), md6.M0(2131746521, null)));
        arrayList.add(new zn8(7, R.drawable.msg_premium_avatar, md6.M0(2131746555, null), md6.M0(2131746554, null)));
        arrayList.add(new zn8(24, R.drawable.premium_tags, md6.M0(2131746504, null), md6.M0(2131746502, null)));
        arrayList.add(new zn8(10, R.drawable.msg_premium_icons, md6.M0(2131746553, null), md6.M0(2131746552, null)));
        arrayList.add(new zn8(12, R.drawable.premium_status, md6.M0(2131746537, null), md6.M0(2131746536, null)));
        arrayList.add(new zn8(13, R.drawable.msg_premium_translate, md6.M0(2131746499, null), md6.M0(2131746498, null)));
        arrayList.add(new zn8(22, R.drawable.premium_wallpaper, md6.M0(2131746492, null), md6.M0(2131746491, null)));
        arrayList.add(new zn8(23, R.drawable.premium_colors, md6.M0(2131746518, null), md6.M0(2131746517, null)));
        arrayList.add(new zn8(26, R.drawable.menu_premium_seen, md6.M0(2131746533, null), md6.M0(2131746532, null)));
        arrayList.add(new zn8(28, R.drawable.filled_premium_business, md6.M0(2131743603, null), md6.M0(2131746550, null)));
        arrayList.add(new zn8(38, R.drawable.menu_premium_effects, md6.M0(2131746542, null), md6.M0(2131746541, null)));
        arrayList.add(new zn8(39, R.drawable.msg_premium_icons, md6.M0(2131746501, null), md6.M0(2131746500, null)));
        arrayList.add(new zn8(41, R.drawable.filled_sharing_off2_24, md6.M0(2131746511, null), md6.M0(2131746510, null)));
        arrayList.add(new zn8(42, R.drawable.premium_ai_editor, md6.M0(2131746560, null), md6.M0(2131746559, null)));
        arrayList.add(new zn8(43, R.drawable.premium_rich_editor, md6.M0(2131746513, null), md6.M0(2131746512, null)));
        SparseIntArray sparseIntArray = w1.J0;
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((zn8) arrayList.get(i2)).a, -1) == -1) {
                    boolean z = i21.a;
                }
            }
        }
        Collections.sort(arrayList, new n97(w1, b));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x024e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B0(int i, View view) {
        ao8 ao8Var;
        cn cnVar;
        hn8 hn8Var;
        int i2;
        int i3;
        if (getUserConfig().o()) {
            if (i == this.showAdsRow) {
                x8d c2 = getMessagesController().c2(getUserConfig().e());
                if (c2 != null) {
                    wre wreVar = (wre) view;
                    wreVar.setChecked(!wreVar.d());
                    c2.sponsored_enabled = wreVar.d();
                    wyd wydVar = new wyd();
                    wydVar.enabled = c2.sponsored_enabled;
                    getConnectionsManager().sendRequest(wydVar, new df5(this, (byte) 17));
                    getMessagesStorage().r2(c2, false);
                    return;
                }
                return;
            }
            if (view instanceof hn8) {
                hn8 hn8Var2 = (hn8) view;
                boolean z = this.k0;
                if (!z || !getUserConfig().p()) {
                    D0(this.currentAccount, hn8Var2.f.a);
                    int i4 = this.e;
                    if (i4 >= 0) {
                        ArrayList arrayList = this.d;
                        if (i4 < arrayList.size()) {
                            ao8Var = (ao8) arrayList.get(this.e);
                            showDialog(new gn8(this, getParentActivity(), this.currentAccount, z ? (byte) 1 : (byte) 0, hn8Var2.f.a, false, ao8Var));
                            return;
                        }
                    }
                    ao8Var = null;
                    showDialog(new gn8(this, getParentActivity(), this.currentAccount, z ? (byte) 1 : (byte) 0, hn8Var2.f.a, false, ao8Var));
                    return;
                }
                byte b = hn8Var2.f.a;
                if (b == 29) {
                    presentFragment(new pe6());
                    return;
                }
                if (b == 32) {
                    presentFragment(new w85());
                    return;
                }
                if (b == 33) {
                    we0 we0Var = new we0(null);
                    we0Var.f = -4;
                    presentFragment(we0Var);
                    return;
                }
                if (b == 30) {
                    presentFragment(new hx7());
                    return;
                }
                if (b == 34) {
                    presentFragment(new ag2());
                    return;
                }
                if (b == 31) {
                    presentFragment(new l29());
                    return;
                }
                if (b == 14) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("dialog_id", yhf.h(this.currentAccount).e());
                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                    presentFragment(new do6(bundle, null));
                    return;
                }
                if (b != 12) {
                    if (b == 35) {
                        FiltersSetupActivity filtersSetupActivity = new FiltersSetupActivity();
                        filtersSetupActivity.f = true;
                        presentFragment(filtersSetupActivity);
                        return;
                    } else if (b == 36) {
                        presentFragment(new g51());
                        return;
                    } else {
                        if (b == 37) {
                            presentFragment(new n51(r10));
                            return;
                        }
                        return;
                    }
                }
                Long i5 = hif.i(getUserConfig().f());
                pa7 pa7Var = new pa7(this, hn8Var2, (byte) 10);
                if (this.y0 == null) {
                    u0a[] u0aVarArr = new u0a[1];
                    boolean z2 = ((float) (hn8Var2.getHeight() + hn8Var2.getTop())) > ((float) this.a.getMeasuredHeight()) / 2.0f;
                    float M = pm.M(330.0f);
                    Point point = pm.q;
                    int min = (int) Math.min(M, point.y * 0.75f);
                    int min2 = (int) Math.min(pm.M(324.0f), point.x * 0.95f);
                    cn cnVar2 = hn8Var2.h;
                    if (cnVar2 != null) {
                        Drawable[] drawableArr = cnVar2.f;
                        Drawable drawable = drawableArr[1];
                        if (drawable != null) {
                            if (drawable instanceof en) {
                                ((en) drawable).n(cnVar2);
                            }
                            drawableArr[1] = null;
                        }
                        cn cnVar3 = hn8Var2.h;
                        if (cnVar3 != null) {
                            cnVar3.f();
                            hn8Var2.c();
                            Rect rect = pm.Q;
                            rect.set(hn8Var2.h.getBounds());
                            int M2 = z2 ? (pm.M(12.0f) + (-rect.centerY())) - min : (-(hn8Var2.getHeight() - rect.centerY())) - pm.M(16.0f);
                            i3 = rect.centerX() - (point.x - min2);
                            cnVar = cnVar3;
                            i2 = M2;
                        } else {
                            cnVar = cnVar3;
                            i2 = 0;
                            i3 = 0;
                        }
                        hn8Var = hn8Var2;
                    } else {
                        cnVar = null;
                        hn8Var = null;
                        i2 = 0;
                        i3 = 0;
                    }
                    int i6 = i2;
                    wh1 wh1Var = new wh1(this, this, getParentActivity(), Integer.valueOf(i3), z2 ? 12 : 0, getResourceProvider(), z2 ? 24 : 16, pa7Var, u0aVarArr);
                    wh1Var.k1 = true;
                    wh1Var.setSelected(i5);
                    wh1Var.setSaveState(3);
                    wh1Var.x(cnVar, hn8Var);
                    vn8 vn8Var = new vn8(this, wh1Var);
                    this.y0 = vn8Var;
                    u0aVarArr[0] = vn8Var;
                    vn8Var.showAsDropDown(hn8Var2, 0, i6, 53);
                    u0aVarArr[0].a();
                }
            }
        }
    }

    public final void F0() {
        yn8 yn8Var;
        if (this.h0.getMeasuredWidth() == 0 || this.h0.getMeasuredHeight() == 0 || (yn8Var = this.Y) == null || yn8Var.d == null) {
            return;
        }
        if (!this.l0) {
            int measuredWidth = this.h0.getMeasuredWidth();
            int measuredHeight = this.h0.getMeasuredHeight();
            jn8 jn8Var = this.q0;
            jn8Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
            Canvas canvas = this.p0;
            canvas.save();
            canvas.scale(100.0f / this.h0.getMeasuredWidth(), 100.0f / this.h0.getMeasuredHeight());
            canvas.drawRect(0.0f, 0.0f, this.h0.getMeasuredWidth(), this.h0.getMeasuredHeight(), jn8Var.f);
            canvas.restore();
            this.Y.d.setBackgroundBitmap(this.o0);
            return;
        }
        int f = im2.f(0.5f, getThemedColor(eve.vk), getThemedColor(eve.b5));
        g94 g94Var = this.v0;
        g94 g94Var2 = this.Y.d;
        if (g94Var == g94Var2 && this.w0 == f) {
            return;
        }
        this.v0 = g94Var2;
        this.w0 = f;
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        new Canvas(createBitmap).drawColor(f);
        this.Y.d.setBackgroundBitmap(createBitmap);
    }

    public final void G0(boolean z) {
        if (this.i0 != null) {
            boolean p = getUserConfig().p();
            ArrayList arrayList = this.d;
            if (!p || this.f == null || this.e >= arrayList.size() || ((ao8) arrayList.get(this.e)).a.months >= this.f.a.months) {
                if (md6.a0) {
                    z = false;
                }
                if (!i21.b() && (!vj0.h().j() || arrayList.isEmpty() || this.e >= arrayList.size() || ((ao8) arrayList.get(this.e)).f == null)) {
                    this.i0.b(md6.M0(2131748415, null), null, z);
                    this.O.setOnClickListener(new t20((byte) 1));
                    this.i0.setFlickerDisabled(true);
                } else {
                    if (arrayList.isEmpty() || this.e >= arrayList.size()) {
                        return;
                    }
                    this.i0.b(A0(this.currentAccount, (ao8) arrayList.get(this.e)), null, z);
                    this.O.setOnClickListener(new cl8(this, (byte) 2));
                    this.i0.setFlickerDisabled(false);
                }
            }
        }
    }

    public final void H0() {
        rt4 rt4Var;
        if (this.Y == null || this.actionBar == null) {
            return;
        }
        boolean z = this.l0;
        int v0 = eve.v0(null, z ? eve.A6 : eve.Ck, false);
        if (v0 != this.x0) {
            this.x0 = v0;
            this.actionBar.M(v0, true);
            this.actionBar.M(v0, false);
        }
        int i = eve.Ck;
        int p = im2.p(eve.v0(null, i, false), 60);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar.t0 != p) {
            aVar.L(p, false);
        }
        this.Z.a.g();
        yn8 yn8Var = this.Y;
        if (yn8Var != null) {
            yn8Var.a.setTextColor(eve.v0(null, z ? eve.A6 : i, false));
            TextView textView = this.Y.b;
            if (z) {
                i = eve.A6;
            }
            textView.setTextColor(eve.v0(null, i, false));
            g94 g94Var = this.Y.d;
            if (g94Var != null && (rt4Var = g94Var.b) != null) {
                if (z) {
                    rt4Var.z = eve.Gk;
                    rt4Var.A = eve.Hk;
                }
                rt4Var.b();
            }
        }
        F0();
    }

    public final void I0(boolean z) {
        g94 g94Var;
        if (z != this.d0) {
            this.d0 = z;
            yn8 yn8Var = this.Y;
            if (yn8Var != null && (g94Var = yn8Var.d) != null) {
                g94Var.setDialogVisible(z);
            }
            this.Z.setPaused(z);
            this.h0.invalidate();
        }
    }

    public final void J0() {
        ao8 ao8Var;
        this.y = -1;
        this.I = -1;
        this.s = -1;
        this.w = -1;
        this.x = -1;
        this.K = -1;
        this.showAdsRow = -1;
        this.L = -1;
        this.h = 1;
        this.n = true;
        int size = this.b.size() + 1;
        this.h = size;
        this.r = size;
        boolean z = this.k0;
        if (z && getUserConfig().p()) {
            int i = this.h;
            int i2 = i + 1;
            this.y = i;
            int i3 = i + 2;
            this.h = i3;
            this.s = i2;
            this.w = i3;
            int size2 = this.c.size() + i3;
            this.h = size2;
            this.x = size2;
        }
        int i4 = this.h;
        this.H = i4;
        this.h = i4 + 2;
        this.J = i4 + 1;
        if (z && getUserConfig().p()) {
            int i5 = this.h;
            this.K = i5;
            this.showAdsRow = i5 + 1;
            this.h = i5 + 3;
            this.L = i5 + 2;
        }
        pm.Y3(this.N, (getUserConfig().p() && ((ao8Var = this.f) == null || ao8Var.a.months >= ((ao8) this.d.get(this.e)).a.months || this.t0)) ? false : true, 1.0f, true, false);
        int M = this.N.getVisibility() == 0 ? pm.M(64.0f) : 0;
        qe4 qe4Var = this.T;
        qe4Var.M = (this.b0 + M) - pm.M(16.0f);
        qe4Var.o1();
        this.T.S = M;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        g94 g94Var;
        yn8 yn8Var = this.Y;
        return yn8Var == null || (g94Var = yn8Var.d) == null || !g94Var.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.D0 = new wc0(this, (byte) 7);
        byte b = 1;
        this.hasOwnBackground = true;
        byte b2 = 0;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, pm.M(28.0f), new int[]{1308622847, 0, 452984831}, new float[]{0.0f, 0.5f, 1.0f}, tileMode);
        Paint paint = this.U;
        paint.setShader(linearGradient);
        paint.setStyle(Paint.Style.STROKE);
        int v0 = eve.v0(null, eve.xk, false);
        int v02 = eve.v0(null, eve.wk, false);
        int i = eve.vk;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, 100.0f, new int[]{v0, v02, eve.v0(null, i, false), eve.v0(null, eve.uk, false), eve.v0(null, eve.tk, false)}, new float[]{0.0f, 0.32f, 0.5f, 0.7f, 1.0f}, tileMode);
        this.V = linearGradient2;
        linearGradient2.setLocalMatrix(this.W);
        this.X.setShader(this.V);
        this.P = new hn8(context, null);
        this.Q = new io8(context);
        ArrayList arrayList = this.b;
        arrayList.clear();
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        int i2 = this.currentAccount;
        boolean z = this.k0;
        if (z) {
            y0(i2, arrayList, false);
            y0(this.currentAccount, arrayList2, true);
            p29.f(this.currentAccount).h();
            if (getUserConfig().p()) {
                m5c m5cVar = new m5c();
                m5cVar.short_name = "RestrictedEmoji";
                ut6.e0(this.currentAccount).o0(m5cVar, false);
                y41.a(this.currentAccount).c(null);
                if (getMessagesController().R0.isEmpty()) {
                    getMessagesController().o3();
                }
                r51 d = r51.d(this.currentAccount);
                if (!d.d) {
                    d.e(true, false);
                }
            }
        } else {
            z0(i2, arrayList);
        }
        Rect rect = new Rect();
        Drawable e = b50.e(context, R.drawable.sheet_shadow_round);
        this.M = e;
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(eve.b5), PorterDuff.Mode.MULTIPLY));
        this.M.getPadding(rect);
        this.b0 = pm.m;
        this.h0 = new un8(this, context);
        vrf vrfVar = new vrf(this.h0);
        un8 un8Var = this.h0;
        bn0 bn0Var = this.B0;
        bn0Var.h = vrfVar;
        bn0Var.i = un8Var;
        vrf vrfVar2 = new vrf(this.h0);
        un8 un8Var2 = this.h0;
        bn0 bn0Var2 = this.C0;
        bn0Var2.h = vrfVar2;
        bn0Var2.i = un8Var2;
        a89 a89Var = new a89(context, null);
        this.a = a89Var;
        a89Var.setClipToOutline(true);
        this.a.setOutlineProvider(new tm0(this, (byte) 8));
        this.a.J0(new tn8(this, b2));
        this.a.setCaptureSectionsDecoratorAllowed(true);
        this.a.setLegacySections(true);
        this.a.setSections(true);
        this.a.setClipToPadding(false);
        a89 a89Var2 = this.a;
        qe4 qe4Var = new qe4((pm.M(68.0f) + this.b0) - pm.M(16.0f), this.a);
        this.T = qe4Var;
        a89Var2.setLayoutManager(qe4Var);
        this.T.R = true;
        this.a.setAdapter(new y(this));
        this.a.l(new d67(this, (byte) 9));
        this.Y = new yn8(this, context);
        ita itaVar = new ita(context);
        this.Z = itaVar;
        itaVar.c();
        if (z) {
            ita itaVar2 = this.Z;
            if (this.l0) {
                hta htaVar = itaVar2.a;
                htaVar.q = true;
                htaVar.J = false;
                htaVar.H = true;
                htaVar.I = true;
                htaVar.k = pm.M(-14.0f);
                hta htaVar2 = this.Z.a;
                htaVar2.x = (short) 2000;
                htaVar2.y = (short) 3000;
                htaVar2.r = (byte) 16;
                htaVar2.G = false;
                htaVar2.N = 28;
                htaVar2.P = i;
            } else {
                hta htaVar3 = itaVar2.a;
                htaVar3.I = true;
                htaVar3.k = pm.M(28.0f);
                hta htaVar4 = this.Z.a;
                htaVar4.x = (short) 2000;
                htaVar4.y = (short) 3000;
                htaVar4.r = (byte) 16;
                htaVar4.G = false;
                htaVar4.N = 28;
            }
        }
        this.Y.d.setStarParticlesView(this.Z);
        this.h0.addView(this.Z, f2i.c(-2.0f, -1));
        this.h0.addView(this.Y, f2i.c(-2.0f, -1));
        this.a.setOnItemClickListener(new ah4(this, (byte) 23));
        this.h0.addView(this.a, f2i.d(-1, -1.0f, jq7.D1, 0.0f, 0.0f, 0.0f, -48.0f));
        this.O = new FrameLayout(context);
        xm8 xm8Var = new xm8(getResourceProvider(), context, false);
        this.i0 = xm8Var;
        xm8Var.Q = true;
        xm8Var.setClickable(false);
        xm8Var.y.setClickable(false);
        xm8Var.setStateListAnimator(null);
        G0(false);
        this.N = new FrameLayout(context);
        this.O.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        this.O.addView(this.i0, f2i.c(-1.0f, -1));
        FrameLayout frameLayout = this.O;
        zm0 c = bn0Var.c(frameLayout, null, false);
        c.q(n3h.j(this.resourceProvider));
        c.s(pm.M(28.0f));
        c.r(pm.M(5.0f));
        frameLayout.setBackground(c);
        bai.b(this.O, 0.02f, 1.5f);
        this.N.addView(this.O, f2i.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        in0 in0Var = new in0(bn0Var.c(this.N, null, false));
        in0Var.b(pm.M(40.0f), false);
        this.z0 = new in0(bn0Var.c(this.h0, null, false));
        this.N.setBackground(in0Var);
        if (getUserConfig().o()) {
            this.h0.addView(this.N, f2i.e(-1, -2, 80));
        }
        this.fragmentView = this.h0;
        this.actionBar.setBackground(null);
        this.actionBar.setCastShadows(false);
        hm5 hm5Var = this.parentLayout;
        if (hm5Var == null || !((ActionBarLayout) hm5Var).X0) {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.actionBar.setAddToContainer(false);
        this.actionBar.setActionBarMenuOnItemClick(new yk8(this, (byte) 4));
        this.actionBar.setForceSkipTouches(true);
        this.h0.addView(this.actionBar, f2i.e(-1, -2, 48));
        H0();
        J0();
        this.Y.d.m(200L);
        if (this.t0) {
            pm.i3(new tn8(this, b), 400L);
        }
        ut6.e0(this.currentAccount).r1();
        E0(this.m0);
        View view = this.fragmentView;
        ws7 ws7Var = new ws7(this, (byte) 24);
        WeakHashMap weakHashMap = eqf.a;
        wpf.i(view, ws7Var);
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = jq7.s5;
        int i4 = jq7.p5;
        if (i == i3 || i == i4) {
            G0(false);
            this.Y.a();
        }
        if (i == jq7.o5 || i == i4) {
            this.Y.b();
            this.Y.a();
            J0();
            this.a.getAdapter().f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final zt3 getEdgeToEdgeSupportMode() {
        return zt3.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return dbi.a(new p20(this, (byte) 14), eve.uk, eve.vk, eve.wk, eve.xk, eve.yk, eve.zk, eve.Ak, eve.Bk, eve.Ck, eve.Ek, eve.Fk, eve.Dk, eve.Ik);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isActionBarCrossfadeEnabled() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return this.l0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        I0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        if (getMessagesController().R3()) {
            return false;
        }
        jq7.e().b(this, jq7.s5);
        jq7.e().b(this, jq7.o5);
        getNotificationCenter().b(this, jq7.p5);
        if (getMediaDataController().H != null) {
            ArrayList<dsb> arrayList = getMediaDataController().H.videos;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                dsb dsbVar = arrayList.get(i);
                i++;
                sc4.I(this.currentAccount).a0(dsbVar, getMediaDataController().H, 3, 0);
            }
        }
        if (this.k0) {
            e0f.b(this.currentAccount).g();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        jq7.e().n(this, jq7.s5);
        jq7.e().n(this, jq7.o5);
        getNotificationCenter().n(this, jq7.p5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        g94 g94Var;
        super.onPause();
        yn8 yn8Var = this.Y;
        if (yn8Var != null && (g94Var = yn8Var.d) != null) {
            g94Var.setDialogVisible(true);
        }
        ita itaVar = this.Z;
        if (itaVar != null) {
            itaVar.setPaused(true);
        }
        setBulletinDelegate(null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        g94 g94Var;
        super.onResume();
        yn8 yn8Var = this.Y;
        if (yn8Var != null && (g94Var = yn8Var.d) != null) {
            g94Var.setPaused(false);
            this.Y.d.setDialogVisible(false);
        }
        this.Z.setPaused(false);
        setBulletinDelegate(new oz(this, (byte) 18));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        int themedColor = getThemedColor(eve.b5);
        Drawable drawable = this.M;
        if (drawable != null && (drawable != this.G0 || themedColor != this.H0)) {
            this.G0 = drawable;
            this.H0 = themedColor;
            drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        try {
            ita itaVar = this.Z;
            if (itaVar == null || itaVar.a == null || this.h0 == null) {
                return;
            }
            H0();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Dialog showDialog(Dialog dialog) {
        Dialog showDialog = super.showDialog(dialog);
        I0(showDialog != null);
        return showDialog;
    }

    public final void v0() {
        kr3 kr3Var;
        if (Build.VERSION.SDK_INT < 31 || (kr3Var = this.A0) == null) {
            return;
        }
        this.F0.set(0.0f, (this.fragmentView.getMeasuredHeight() - this.s0.d) - pm.M(132.0f), this.fragmentView.getMeasuredWidth(), pm.M(48.0f) + this.fragmentView.getMeasuredHeight());
        kr3Var.g(1, this.E0);
        kr3Var.e(this.D0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
    }

    public PremiumPreviewFragment() {
        this(0, "link");
    }
}
