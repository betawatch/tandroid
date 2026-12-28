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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class PremiumPreviewFragment extends org.telegram.ui.ActionBar.e implements uv7 {
    public final iu3 A0;
    public final kn0 B0;
    public final kn0 C0;
    public cd0 D0;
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
    public mt8 P;
    public ru8 Q;
    public int R;
    public int S;
    public mi4 T;
    public final Paint U;
    public LinearGradient V;
    public final Matrix W;
    public final Paint X;
    public fu8 Y;
    public j3b Z;
    public kf9 a;
    public boolean a0;
    public final ArrayList b;
    public int b0;
    public final ArrayList c;
    public int c0;
    public final ArrayList d;
    public boolean d0;
    public int e;
    public boolean e0;
    public hu8 f;
    public float f0;
    public int g0;
    public int h;
    public zt8 h0;
    public ct8 i0;
    public float j0;
    public final boolean k0;
    public final boolean l0;
    public final String m0;
    public boolean n;
    public boolean n0;
    public final Bitmap o0;
    public final Canvas p0;
    public final ot8 q0;
    public int r;
    public final ot8 r0;
    public int s;
    public dx5 s0;
    int showAdsRow;
    public boolean t0;
    public float u0;
    public yc4 v0;
    public int w;
    public int w0;
    public int x;
    public int x0;
    public int y;
    public bu8 y0;
    public rn0 z0;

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
        this.q0 = new ot8(aje.yk, aje.zk, aje.Ak, aje.Bk, null);
        this.s0 = dx5.e;
        ot8 ot8Var = new ot8(aje.uk, aje.vk, -1, -1, null);
        this.r0 = ot8Var;
        ot8Var.m = true;
        ot8Var.o = 0.0f;
        ot8Var.p = 0.0f;
        ot8Var.q = 1.0f;
        ot8Var.b = 0.0f;
        ot8Var.c = 0.0f;
        ArrayList arrayList = new ArrayList();
        this.E0 = arrayList;
        RectF rectF = new RectF();
        this.F0 = rectF;
        arrayList.add(rectF);
        this.k0 = i;
        if (!aje.I.o() && i == 1) {
            z = true;
        }
        this.l0 = z;
        this.m0 = str;
        jf4 jf4Var = new jf4(this);
        if (Build.VERSION.SDK_INT >= 31) {
            iu3 iu3Var = new iu3(true);
            this.A0 = iu3Var;
            d75 d75Var = new d75(null);
            d75Var.d = iu3Var;
            d75Var.e = -3;
            d75Var.f = jf4Var;
            this.B0 = new kn0(d75Var, d75Var, d75Var);
        } else {
            this.A0 = null;
            this.B0 = new kn0(jf4Var, jf4Var, jf4Var);
        }
        this.C0 = new kn0(jf4Var, jf4Var, jf4Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String A0(int i, hu8 hu8Var) {
        String str;
        String e;
        boolean z = y21.a;
        int i2 = 2131743878;
        if (hu8Var != null) {
            if (!y21.b()) {
                hu8Var.a();
                if (hu8Var.g == null) {
                    return ki6.M0(2131748418, null);
                }
            }
            boolean p = b6f.h(i).p();
            int i3 = hu8Var.a.months;
            boolean z2 = i3 > 12 && i3 % 12 == 0;
            boolean z3 = i3 == 12;
            String f = z3 ? hu8Var.f() : hu8Var.e();
            if (p) {
                i2 = z3 ? 2131743256 : 2131743257;
            } else {
                if (z3) {
                    if (gj7.w1(i).r4.k3.f) {
                        f = hu8Var.e();
                    } else {
                        f = hu8Var.d();
                    }
                } else if (!z2) {
                    f = hu8Var.e();
                } else {
                    if (!gj7.w1(i).r4.k3.f) {
                        return ki6.a0(null, null, 2131743879, hu8Var.d(), ki6.G(hu8Var.a.months / 12, "Years", new Object[0]));
                    }
                    f = hu8Var.e();
                }
                i2 = 2131743884;
            }
            return ki6.a0(null, null, i2, f);
        }
        if (y21.b()) {
            TLRPC.TL_help_premiumPromo tL_help_premiumPromo = sy6.e0(i).H;
            if (tL_help_premiumPromo == null) {
                return ki6.M0(2131743883, null);
            }
            ArrayList<dkc> arrayList = tL_help_premiumPromo.period_options;
            int size = arrayList.size();
            int i4 = 0;
            dkc dkcVar = null;
            while (true) {
                if (i4 >= size) {
                    break;
                }
                dkc dkcVar2 = arrayList.get(i4);
                i4++;
                dkc dkcVar3 = dkcVar2;
                int i5 = dkcVar3.months;
                if (i5 == 12) {
                    dkcVar = dkcVar3;
                    break;
                }
                if (dkcVar == null && i5 == 1) {
                    dkcVar = dkcVar3;
                }
            }
            if (dkcVar == null) {
                return ki6.M0(2131743883, null);
            }
            if (dkcVar.months != 12) {
                e = ck0.h().e(dkcVar.amount, dkcVar.currency);
            } else {
                if (!gj7.w1(i).r4.k3.f) {
                    e = ck0.h().e(dkcVar.amount, dkcVar.currency);
                    return ki6.a0(null, null, i2, e);
                }
                e = ck0.h().e(dkcVar.amount / 12, dkcVar.currency);
            }
            i2 = 2131743884;
            return ki6.a0(null, null, i2, e);
        }
        ix8 ix8Var = ck0.l;
        if (ix8Var != null) {
            ArrayList arrayList2 = ix8Var.h;
            if (!arrayList2.isEmpty()) {
                ArrayList arrayList3 = ((hx8) arrayList2.get(0)).b.a;
                int size2 = arrayList3.size();
                int i6 = 0;
                str = null;
                while (true) {
                    if (i6 >= size2) {
                        break;
                    }
                    Object obj = arrayList3.get(i6);
                    i6++;
                    gx8 gx8Var = (gx8) obj;
                    if (gx8Var.d.equals("P1M")) {
                        str = gx8Var.a;
                    } else if (gx8Var.d.equals("P1Y")) {
                        if (gj7.w1(i).r4.k3.f) {
                            ck0.h();
                            str = ck0.f(gx8Var.c, 6, gx8Var.b / 12, false);
                        } else {
                            ck0.h();
                            str = ck0.f(gx8Var.c, 6, gx8Var.b, false);
                        }
                    }
                }
                i2 = 2131743884;
                return str != null ? ki6.M0(2131748418, null) : ki6.a0(null, null, i2, str);
            }
        }
        str = null;
        i2 = 2131743884;
        if (str != null) {
        }
    }

    public static void C0() {
        fvd fvdVar = new fvd();
        w1c w1cVar = new w1c();
        w1cVar.time = ConnectionsManager.getInstance(b6f.w0).getCurrentTime();
        w1cVar.type = "premium.promo_screen_accept";
        w1cVar.data = new bac();
        fvdVar.events.add(w1cVar);
        ConnectionsManager.getInstance(b6f.w0).sendRequest(fvdVar, new ag1((byte) 2));
    }

    public static void D0(int i, int i2) {
        fvd fvdVar = new fvd();
        w1c w1cVar = new w1c();
        w1cVar.time = ConnectionsManager.getInstance(i).getCurrentTime();
        w1cVar.type = "premium.promo_screen_tap";
        dac dacVar = new dac();
        w1cVar.data = dacVar;
        x9c x9cVar = new x9c();
        String x0 = x0(i2);
        if (x0 != null) {
            eac eacVar = new eac();
            eacVar.value = x0;
            x9cVar.value = eacVar;
        } else {
            x9cVar.value = new bac();
        }
        x9cVar.key = "item";
        dacVar.value.add(x9cVar);
        fvdVar.events.add(w1cVar);
        ConnectionsManager.getInstance(i).sendRequest(fvdVar, new ag1((byte) 2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void E0(String str) {
        bac bacVar;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(b6f.w0);
        fvd fvdVar = new fvd();
        w1c w1cVar = new w1c();
        w1cVar.time = connectionsManager.getCurrentTime();
        w1cVar.type = "premium.promo_screen_show";
        dac dacVar = new dac();
        w1cVar.data = dacVar;
        x9c x9cVar = new x9c();
        if (str != null) {
            eac eacVar = new eac();
            eacVar.value = str;
            bacVar = eacVar;
        } else {
            bacVar = new bac();
        }
        x9cVar.key = "source";
        x9cVar.value = bacVar;
        dacVar.value.add(x9cVar);
        fvdVar.events.add(w1cVar);
        connectionsManager.sendRequest(fvdVar, new ag1((byte) 2));
    }

    public static void w0(org.telegram.ui.ActionBar.e eVar, hu8 hu8Var, String str, thg thgVar) {
        dkc dkcVar;
        String str2;
        TLRPC.TL_help_premiumPromo tL_help_premiumPromo;
        boolean z = y21.a;
        int currentAccount = eVar == null ? b6f.w0 : eVar.getCurrentAccount();
        if (gj7.w1(currentAccount).B2()) {
            jog.b(currentAccount);
            return;
        }
        if (hu8Var == null && (tL_help_premiumPromo = sy6.e0(currentAccount).H) != null) {
            ArrayList<dkc> arrayList = tL_help_premiumPromo.period_options;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                dkc dkcVar2 = arrayList.get(i);
                i++;
                dkc dkcVar3 = dkcVar2;
                int i2 = dkcVar3.months;
                if (i2 == 1) {
                    hu8Var = new hu8(dkcVar3);
                } else if (i2 == 12) {
                    hu8Var = new hu8(dkcVar3);
                    break;
                }
            }
        }
        hu8 hu8Var2 = hu8Var;
        C0();
        if (!y21.b()) {
            ix8 ix8Var = ck0.l;
            if (ix8Var == null || ix8Var.h.isEmpty()) {
                return;
            }
            if (hu8Var2.f == null) {
                hu8Var2.f = ck0.l;
            }
            hu8Var2.a();
            if (hu8Var2.g == null) {
                return;
            }
            ck0.h().p("subs", new no((Object) eVar, currentAccount, (Object) thgVar, (Object) hu8Var2, (byte) 8));
            return;
        }
        Activity parentActivity = eVar != null ? eVar.getParentActivity() : LaunchActivity.N1;
        if (parentActivity instanceof LaunchActivity) {
            LaunchActivity launchActivity = (LaunchActivity) parentActivity;
            if (hu8Var2 != null && (dkcVar = hu8Var2.a) != null && (str2 = dkcVar.bot_url) != null) {
                Uri parse = Uri.parse(str2);
                if (parse.getHost().equals("t.me") && !parse.getPath().startsWith("/$") && !parse.getPath().startsWith("/invoice/")) {
                    launchActivity.a1 = true;
                }
                e21.u(launchActivity, hu8Var2.a.bot_url);
                return;
            }
            gj7 w1 = gj7.w1(currentAccount);
            if (TextUtils.isEmpty((String) w1.r4.U0.g)) {
                if (TextUtils.isEmpty((String) w1.r4.W0.g)) {
                    return;
                }
                launchActivity.g0(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/$" + ((String) w1.r4.W0.g))), null);
                return;
            }
            launchActivity.a1 = true;
            launchActivity.g0(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/" + ((String) w1.r4.U0.g) + "?start=" + str)), null);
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
            case yv7.S /* 30 */:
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
        gj7 w1 = gj7.w1(i);
        SparseIntArray sparseIntArray = w1.K0;
        if (z) {
            arrayList.add(new gu8(12, R.drawable.filled_premium_status2, ki6.M0(2131746582, null), ki6.M0(2131746581, null)));
            arrayList.add(new gu8(35, R.drawable.premium_tags, ki6.M0(2131746568, null), ki6.M0(2131746567, null)));
            arrayList.add(new gu8(14, R.drawable.filled_premium_camera, ki6.M0(2131746580, null), ki6.M0(2131746579, null)));
        } else {
            arrayList.add(new gu8(29, R.drawable.filled_location, ki6.M0(2131746619, null), ki6.M0(2131746618, null)));
            arrayList.add(new gu8(30, R.drawable.filled_premium_hours, ki6.M0(2131746617, null), ki6.M0(2131746616, null)));
            arrayList.add(new gu8(31, R.drawable.filled_open_message, ki6.M0(2131746615, null), ki6.M0(2131746614, null)));
            arrayList.add(new gu8(32, R.drawable.premium_status, ki6.M0(2131746623, null), ki6.M0(2131746622, null)));
            arrayList.add(new gu8(33, R.drawable.filled_premium_away, ki6.M0(2131746630, null), ki6.M0(2131746629, null)));
            arrayList.add(new gu8(34, R.drawable.filled_premium_bots, ki6.M0(2131746625, null), ki6.M0(2131746624, null)));
            arrayList.add(new gu8(37, R.drawable.filled_premium_chatlink, ki6.M0(2131746628, null), ki6.M0(2131746627, null)));
            arrayList.add(new gu8(36, R.drawable.filled_premium_intro, ki6.M0(2131746621, null), ki6.M0(2131746620, null)));
        }
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((gu8) arrayList.get(i2)).a, -1) == -1) {
                    boolean z2 = y21.a;
                }
            }
        }
        Collections.sort(arrayList, new ye7(w1, (byte) 3));
    }

    public static void z0(int i, ArrayList arrayList) {
        gj7 w1 = gj7.w1(i);
        String M0 = ki6.M0(2131746564, null);
        ss ssVar = w1.r4;
        byte b = 4;
        arrayList.add(new gu8(0, R.drawable.msg_premium_limits, M0, ki6.a0(null, null, 2131746563, Integer.valueOf(ssVar.C3.f()), Integer.valueOf(ssVar.q1.f()), Integer.valueOf(ssVar.u1.f()), Integer.valueOf(ssVar.v1.f()), 4)));
        arrayList.add(new gu8(14, R.drawable.msg_filled_stories, ki6.M0(2131746540, null), ki6.a0(null, null, 2131746539, new Object[0])));
        arrayList.add(new gu8(1, R.drawable.msg_premium_uploads, ki6.M0(2131746530, null), ki6.M0(2131746529, null)));
        arrayList.add(new gu8(2, R.drawable.msg_premium_speed, ki6.M0(2131746578, null), ki6.M0(2131746577, null)));
        arrayList.add(new gu8(8, R.drawable.msg_premium_voice, ki6.M0(2131746528, null), ki6.M0(2131746527, null)));
        arrayList.add(new gu8(3, R.drawable.msg_premium_ads, ki6.M0(2131746558, null), ki6.M0(2131746557, null)));
        arrayList.add(new gu8(4, R.drawable.msg_premium_reactions, ki6.M0(2131746548, null), ki6.M0(2131746547, null)));
        arrayList.add(new gu8(5, R.drawable.msg_premium_stickers, ki6.M0(2131746542, null), ki6.M0(2131746541, null)));
        arrayList.add(new gu8(11, R.drawable.msg_premium_emoji, ki6.M0(2131746573, null), ki6.M0(2131746572, null)));
        arrayList.add(new gu8(9, R.drawable.menu_premium_tools, ki6.M0(2131746591, null), ki6.M0(2131746590, null)));
        arrayList.add(new gu8(6, R.drawable.msg_premium_badge, ki6.M0(2131746553, null), ki6.M0(2131746552, null)));
        arrayList.add(new gu8(27, R.drawable.filled_messages_paid, ki6.M0(2131746555, null), ki6.M0(2131746554, null)));
        arrayList.add(new gu8(7, R.drawable.msg_premium_avatar, ki6.M0(2131746588, null), ki6.M0(2131746587, null)));
        arrayList.add(new gu8(24, R.drawable.premium_tags, ki6.M0(2131746537, null), ki6.M0(2131746535, null)));
        arrayList.add(new gu8(10, R.drawable.msg_premium_icons, ki6.M0(2131746586, null), ki6.M0(2131746585, null)));
        arrayList.add(new gu8(12, R.drawable.premium_status, ki6.M0(2131746570, null), ki6.M0(2131746569, null)));
        arrayList.add(new gu8(13, R.drawable.msg_premium_translate, ki6.M0(2131746532, null), ki6.M0(2131746531, null)));
        arrayList.add(new gu8(22, R.drawable.premium_wallpaper, ki6.M0(2131746525, null), ki6.M0(2131746524, null)));
        arrayList.add(new gu8(23, R.drawable.premium_colors, ki6.M0(2131746551, null), ki6.M0(2131746550, null)));
        arrayList.add(new gu8(26, R.drawable.menu_premium_seen, ki6.M0(2131746566, null), ki6.M0(2131746565, null)));
        arrayList.add(new gu8(28, R.drawable.filled_premium_business, ki6.M0(2131743701, null), ki6.M0(2131746583, null)));
        arrayList.add(new gu8(38, R.drawable.menu_premium_effects, ki6.M0(2131746575, null), ki6.M0(2131746574, null)));
        arrayList.add(new gu8(39, R.drawable.msg_premium_icons, ki6.M0(2131746534, null), ki6.M0(2131746533, null)));
        arrayList.add(new gu8(41, R.drawable.filled_sharing_off2_24, ki6.M0(2131746544, null), ki6.M0(2131746543, null)));
        arrayList.add(new gu8(42, R.drawable.premium_ai_editor, ki6.M0(2131746593, null), ki6.M0(2131746592, null)));
        arrayList.add(new gu8(43, R.drawable.premium_rich_editor, ki6.M0(2131746546, null), ki6.M0(2131746545, null)));
        SparseIntArray sparseIntArray = w1.J0;
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((gu8) arrayList.get(i2)).a, -1) == -1) {
                    boolean z = y21.a;
                }
            }
        }
        Collections.sort(arrayList, new ye7(w1, b));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x024e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B0(int i, View view) {
        hu8 hu8Var;
        an anVar;
        mt8 mt8Var;
        int i2;
        int i3;
        if (getUserConfig().o()) {
            if (i == this.showAdsRow) {
                rzc c2 = getMessagesController().c2(getUserConfig().e());
                if (c2 != null) {
                    tfe tfeVar = (tfe) view;
                    tfeVar.setChecked(!tfeVar.d());
                    c2.sponsored_enabled = tfeVar.d();
                    umd umdVar = new umd();
                    umdVar.enabled = c2.sponsored_enabled;
                    getConnectionsManager().sendRequest(umdVar, new wj5(this, (byte) 17));
                    getMessagesStorage().q2(c2, false);
                    return;
                }
                return;
            }
            if (view instanceof mt8) {
                mt8 mt8Var2 = (mt8) view;
                boolean z = this.k0;
                if (!z || !getUserConfig().p()) {
                    D0(this.currentAccount, mt8Var2.f.a);
                    int i4 = this.e;
                    if (i4 >= 0) {
                        ArrayList arrayList = this.d;
                        if (i4 < arrayList.size()) {
                            hu8Var = (hu8) arrayList.get(this.e);
                            showDialog(new lt8(this, getParentActivity(), this.currentAccount, z ? (byte) 1 : (byte) 0, mt8Var2.f.a, false, hu8Var));
                            return;
                        }
                    }
                    hu8Var = null;
                    showDialog(new lt8(this, getParentActivity(), this.currentAccount, z ? (byte) 1 : (byte) 0, mt8Var2.f.a, false, hu8Var));
                    return;
                }
                byte b = mt8Var2.f.a;
                if (b == 29) {
                    presentFragment(new pj6());
                    return;
                }
                if (b == 32) {
                    presentFragment(new kd5());
                    return;
                }
                if (b == 33) {
                    cf0 cf0Var = new cf0(null);
                    cf0Var.f = -4;
                    presentFragment(cf0Var);
                    return;
                }
                if (b == 30) {
                    presentFragment(new q28());
                    return;
                }
                if (b == 34) {
                    presentFragment(new hi2());
                    return;
                }
                if (b == 31) {
                    presentFragment(new m99());
                    return;
                }
                if (b == 14) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("dialog_id", b6f.h(this.currentAccount).e());
                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                    presentFragment(new zs6(bundle, null));
                    return;
                }
                if (b != 12) {
                    if (b == 35) {
                        FiltersSetupActivity filtersSetupActivity = new FiltersSetupActivity();
                        filtersSetupActivity.f = true;
                        presentFragment(filtersSetupActivity);
                        return;
                    } else if (b == 36) {
                        presentFragment(new x51());
                        return;
                    } else {
                        if (b == 37) {
                            presentFragment(new e61(r10));
                            return;
                        }
                        return;
                    }
                }
                Long h = n6f.h(getUserConfig().f());
                yf7 yf7Var = new yf7(this, mt8Var2, (byte) 10);
                if (this.y0 == null) {
                    m9a[] m9aVarArr = new m9a[1];
                    boolean z2 = ((float) (mt8Var2.getHeight() + mt8Var2.getTop())) > ((float) this.a.getMeasuredHeight()) / 2.0f;
                    float M = nm.M(330.0f);
                    Point point = nm.q;
                    int min = (int) Math.min(M, point.y * 0.75f);
                    int min2 = (int) Math.min(nm.M(324.0f), point.x * 0.95f);
                    an anVar2 = mt8Var2.h;
                    if (anVar2 != null) {
                        Drawable[] drawableArr = anVar2.f;
                        Drawable drawable = drawableArr[1];
                        if (drawable != null) {
                            if (drawable instanceof cn) {
                                ((cn) drawable).n(anVar2);
                            }
                            drawableArr[1] = null;
                        }
                        an anVar3 = mt8Var2.h;
                        if (anVar3 != null) {
                            anVar3.f();
                            mt8Var2.c();
                            Rect rect = nm.Q;
                            rect.set(mt8Var2.h.getBounds());
                            int M2 = z2 ? (nm.M(12.0f) + (-rect.centerY())) - min : (-(mt8Var2.getHeight() - rect.centerY())) - nm.M(16.0f);
                            i3 = rect.centerX() - (point.x - min2);
                            anVar = anVar3;
                            i2 = M2;
                        } else {
                            anVar = anVar3;
                            i2 = 0;
                            i3 = 0;
                        }
                        mt8Var = mt8Var2;
                    } else {
                        anVar = null;
                        mt8Var = null;
                        i2 = 0;
                        i3 = 0;
                    }
                    int i5 = i2;
                    au8 au8Var = new au8(this, this, getParentActivity(), Integer.valueOf(i3), z2 ? 12 : 0, getResourceProvider(), z2 ? 24 : 16, yf7Var, m9aVarArr);
                    au8Var.k1 = true;
                    au8Var.setSelected(h);
                    au8Var.setSaveState(3);
                    au8Var.x(anVar, mt8Var);
                    bu8 bu8Var = new bu8(this, au8Var);
                    this.y0 = bu8Var;
                    m9aVarArr[0] = bu8Var;
                    bu8Var.showAsDropDown(mt8Var2, 0, i5, 53);
                    m9aVarArr[0].a();
                }
            }
        }
    }

    public final void F0() {
        fu8 fu8Var;
        if (this.h0.getMeasuredWidth() == 0 || this.h0.getMeasuredHeight() == 0 || (fu8Var = this.Y) == null || fu8Var.d == null) {
            return;
        }
        if (!this.l0) {
            int measuredWidth = this.h0.getMeasuredWidth();
            int measuredHeight = this.h0.getMeasuredHeight();
            ot8 ot8Var = this.q0;
            ot8Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
            Canvas canvas = this.p0;
            canvas.save();
            canvas.scale(100.0f / this.h0.getMeasuredWidth(), 100.0f / this.h0.getMeasuredHeight());
            canvas.drawRect(0.0f, 0.0f, this.h0.getMeasuredWidth(), this.h0.getMeasuredHeight(), ot8Var.f);
            canvas.restore();
            this.Y.d.setBackgroundBitmap(this.o0);
            return;
        }
        int f = ro2.f(0.5f, getThemedColor(aje.vk), getThemedColor(aje.b5));
        yc4 yc4Var = this.v0;
        yc4 yc4Var2 = this.Y.d;
        if (yc4Var == yc4Var2 && this.w0 == f) {
            return;
        }
        this.v0 = yc4Var2;
        this.w0 = f;
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        new Canvas(createBitmap).drawColor(f);
        this.Y.d.setBackgroundBitmap(createBitmap);
    }

    public final void G0(boolean z) {
        if (this.i0 != null) {
            boolean p = getUserConfig().p();
            ArrayList arrayList = this.d;
            if (!p || this.f == null || this.e >= arrayList.size() || ((hu8) arrayList.get(this.e)).a.months >= this.f.a.months) {
                if (ki6.a0) {
                    z = false;
                }
                if (!y21.b() && (!ck0.h().j() || arrayList.isEmpty() || this.e >= arrayList.size() || ((hu8) arrayList.get(this.e)).f == null)) {
                    this.i0.b(ki6.M0(2131748418, null), null, z);
                    this.O.setOnClickListener(new z20((byte) 1));
                    this.i0.setFlickerDisabled(true);
                } else {
                    if (arrayList.isEmpty() || this.e >= arrayList.size()) {
                        return;
                    }
                    this.i0.b(A0(this.currentAccount, (hu8) arrayList.get(this.e)), null, z);
                    this.O.setOnClickListener(new fr8(this, (byte) 2));
                    this.i0.setFlickerDisabled(false);
                }
            }
        }
    }

    public final void H0() {
        ay4 ay4Var;
        if (this.Y == null || this.actionBar == null) {
            return;
        }
        boolean z = this.l0;
        int v0 = aje.v0(null, z ? aje.A6 : aje.Ck, false);
        if (v0 != this.x0) {
            this.x0 = v0;
            this.actionBar.M(v0, true);
            this.actionBar.M(v0, false);
        }
        int i = aje.Ck;
        int p = ro2.p(aje.v0(null, i, false), 60);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar.t0 != p) {
            aVar.L(p, false);
        }
        this.Z.a.g();
        fu8 fu8Var = this.Y;
        if (fu8Var != null) {
            fu8Var.a.setTextColor(aje.v0(null, z ? aje.A6 : i, false));
            TextView textView = this.Y.b;
            if (z) {
                i = aje.A6;
            }
            textView.setTextColor(aje.v0(null, i, false));
            yc4 yc4Var = this.Y.d;
            if (yc4Var != null && (ay4Var = yc4Var.b) != null) {
                if (z) {
                    ay4Var.z = aje.Gk;
                    ay4Var.A = aje.Hk;
                }
                ay4Var.b();
            }
        }
        F0();
    }

    public final void I0(boolean z) {
        yc4 yc4Var;
        if (z != this.d0) {
            this.d0 = z;
            fu8 fu8Var = this.Y;
            if (fu8Var != null && (yc4Var = fu8Var.d) != null) {
                yc4Var.setDialogVisible(z);
            }
            this.Z.setPaused(z);
            this.h0.invalidate();
        }
    }

    public final void J0() {
        hu8 hu8Var;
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
        nm.Y3(this.N, (getUserConfig().p() && ((hu8Var = this.f) == null || hu8Var.a.months >= ((hu8) this.d.get(this.e)).a.months || this.t0)) ? false : true, 1.0f, true, false);
        int M = this.N.getVisibility() == 0 ? nm.M(64.0f) : 0;
        mi4 mi4Var = this.T;
        mi4Var.M = (this.b0 + M) - nm.M(16.0f);
        mi4Var.o1();
        this.T.S = M;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        yc4 yc4Var;
        fu8 fu8Var = this.Y;
        return fu8Var == null || (yc4Var = fu8Var.d) == null || !yc4Var.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.D0 = new cd0(this, (byte) 7);
        byte b = 1;
        this.hasOwnBackground = true;
        byte b2 = 0;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, nm.M(28.0f), new int[]{1308622847, 0, 452984831}, new float[]{0.0f, 0.5f, 1.0f}, tileMode);
        Paint paint = this.U;
        paint.setShader(linearGradient);
        paint.setStyle(Paint.Style.STROKE);
        int v0 = aje.v0(null, aje.xk, false);
        int v02 = aje.v0(null, aje.wk, false);
        int i = aje.vk;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, 100.0f, new int[]{v0, v02, aje.v0(null, i, false), aje.v0(null, aje.uk, false), aje.v0(null, aje.tk, false)}, new float[]{0.0f, 0.32f, 0.5f, 0.7f, 1.0f}, tileMode);
        this.V = linearGradient2;
        linearGradient2.setLocalMatrix(this.W);
        this.X.setShader(this.V);
        this.P = new mt8(context, null);
        this.Q = new ru8(context);
        ArrayList arrayList = this.b;
        arrayList.clear();
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        int i2 = this.currentAccount;
        boolean z = this.k0;
        if (z) {
            y0(i2, arrayList, false);
            y0(this.currentAccount, arrayList2, true);
            q99.f(this.currentAccount).h();
            if (getUserConfig().p()) {
                h8c h8cVar = new h8c();
                h8cVar.short_name = "RestrictedEmoji";
                sy6.e0(this.currentAccount).o0(h8cVar, false);
                p51.a(this.currentAccount).c(null);
                if (getMessagesController().R0.isEmpty()) {
                    getMessagesController().q3();
                }
                i61 d = i61.d(this.currentAccount);
                if (!d.d) {
                    d.e(true, false);
                }
            }
        } else {
            z0(i2, arrayList);
        }
        Rect rect = new Rect();
        Drawable e = h50.e(context, R.drawable.sheet_shadow_round);
        this.M = e;
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(aje.b5), PorterDuff.Mode.MULTIPLY));
        this.M.getPadding(rect);
        this.b0 = nm.m;
        this.h0 = new zt8(this, context);
        wff wffVar = new wff(this.h0);
        zt8 zt8Var = this.h0;
        kn0 kn0Var = this.B0;
        kn0Var.h = wffVar;
        kn0Var.i = zt8Var;
        wff wffVar2 = new wff(this.h0);
        zt8 zt8Var2 = this.h0;
        kn0 kn0Var2 = this.C0;
        kn0Var2.h = wffVar2;
        kn0Var2.i = zt8Var2;
        kf9 kf9Var = new kf9(context, null);
        this.a = kf9Var;
        kf9Var.setClipToOutline(true);
        byte b3 = 8;
        this.a.setOutlineProvider(new cn0(this, b3));
        this.a.J0(new yt8(this, b2));
        this.a.setCaptureSectionsDecoratorAllowed(true);
        this.a.setLegacySections(true);
        this.a.setSections(true);
        this.a.setClipToPadding(false);
        kf9 kf9Var2 = this.a;
        mi4 mi4Var = new mi4((nm.M(68.0f) + this.b0) - nm.M(16.0f), this.a);
        this.T = mi4Var;
        kf9Var2.setLayoutManager(mi4Var);
        this.T.R = true;
        this.a.setAdapter(new y(this));
        this.a.l(new rc7(this, b3));
        this.Y = new fu8(this, context);
        j3b j3bVar = new j3b(context);
        this.Z = j3bVar;
        j3bVar.c();
        if (z) {
            j3b j3bVar2 = this.Z;
            if (this.l0) {
                i3b i3bVar = j3bVar2.a;
                i3bVar.q = true;
                i3bVar.J = false;
                i3bVar.H = true;
                i3bVar.I = true;
                i3bVar.k = nm.M(-14.0f);
                i3b i3bVar2 = this.Z.a;
                i3bVar2.x = (short) 2000;
                i3bVar2.y = (short) 3000;
                i3bVar2.r = (byte) 16;
                i3bVar2.G = false;
                i3bVar2.N = 28;
                i3bVar2.P = i;
            } else {
                i3b i3bVar3 = j3bVar2.a;
                i3bVar3.I = true;
                i3bVar3.k = nm.M(28.0f);
                i3b i3bVar4 = this.Z.a;
                i3bVar4.x = (short) 2000;
                i3bVar4.y = (short) 3000;
                i3bVar4.r = (byte) 16;
                i3bVar4.G = false;
                i3bVar4.N = 28;
            }
        }
        this.Y.d.setStarParticlesView(this.Z);
        this.h0.addView(this.Z, nqh.c(-2.0f, -1));
        this.h0.addView(this.Y, nqh.c(-2.0f, -1));
        this.a.setOnItemClickListener(new dl4(this, (byte) 23));
        this.h0.addView(this.a, nqh.d(-1, -1.0f, yv7.D1, 0.0f, 0.0f, 0.0f, -48.0f));
        this.O = new FrameLayout(context);
        ct8 ct8Var = new ct8(getResourceProvider(), context, false);
        this.i0 = ct8Var;
        ct8Var.Q = true;
        ct8Var.setClickable(false);
        ct8Var.y.setClickable(false);
        ct8Var.setStateListAnimator(null);
        G0(false);
        this.N = new FrameLayout(context);
        this.O.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        this.O.addView(this.i0, nqh.c(-1.0f, -1));
        FrameLayout frameLayout = this.O;
        in0 c = kn0Var.c(frameLayout, null, false);
        c.q(ksg.j(this.resourceProvider));
        c.s(nm.M(28.0f));
        c.r(nm.M(5.0f));
        frameLayout.setBackground(c);
        cxh.b(this.O, 0.02f, 1.5f);
        this.N.addView(this.O, nqh.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        rn0 rn0Var = new rn0(kn0Var.c(this.N, null, false));
        rn0Var.b(nm.M(40.0f), false);
        this.z0 = new rn0(kn0Var.c(this.h0, null, false));
        this.N.setBackground(rn0Var);
        if (getUserConfig().o()) {
            this.h0.addView(this.N, nqh.e(-1, -2, 80));
        }
        this.fragmentView = this.h0;
        this.actionBar.setBackground(null);
        this.actionBar.setCastShadows(false);
        jr5 jr5Var = this.parentLayout;
        if (jr5Var == null || !((ActionBarLayout) jr5Var).X0) {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.actionBar.setAddToContainer(false);
        this.actionBar.setActionBarMenuOnItemClick(new fz5(this, (byte) 29));
        this.actionBar.setForceSkipTouches(true);
        this.h0.addView(this.actionBar, nqh.e(-1, -2, 48));
        H0();
        J0();
        this.Y.d.m(200L);
        if (this.t0) {
            nm.i3(new yt8(this, b), 400L);
        }
        sy6.e0(this.currentAccount).r1();
        E0(this.m0);
        View view = this.fragmentView;
        e58 e58Var = new e58(this, (byte) 18);
        WeakHashMap weakHashMap = fef.a;
        xdf.i(view, e58Var);
        return this.fragmentView;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yv7.s5;
        int i4 = yv7.p5;
        if (i == i3 || i == i4) {
            G0(false);
            this.Y.a();
        }
        if (i == yv7.o5 || i == i4) {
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
    public final yw3 getEdgeToEdgeSupportMode() {
        return yw3.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return sxh.a(new v20(this, (byte) 14), aje.uk, aje.vk, aje.wk, aje.xk, aje.yk, aje.zk, aje.Ak, aje.Bk, aje.Ck, aje.Ek, aje.Fk, aje.Dk, aje.Ik);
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
        if (getMessagesController().T3()) {
            return false;
        }
        yv7.e().b(this, yv7.s5);
        yv7.e().b(this, yv7.o5);
        getNotificationCenter().b(this, yv7.p5);
        if (getMediaDataController().H != null) {
            ArrayList<TLRPC.Document> arrayList = getMediaDataController().H.videos;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.Document document = arrayList.get(i);
                i++;
                og4.I(this.currentAccount).a0(document, getMediaDataController().H, 3, 0);
            }
        }
        if (this.k0) {
            coe.b(this.currentAccount).g();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yv7.e().n(this, yv7.s5);
        yv7.e().n(this, yv7.o5);
        getNotificationCenter().n(this, yv7.p5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        yc4 yc4Var;
        super.onPause();
        fu8 fu8Var = this.Y;
        if (fu8Var != null && (yc4Var = fu8Var.d) != null) {
            yc4Var.setDialogVisible(true);
        }
        j3b j3bVar = this.Z;
        if (j3bVar != null) {
            j3bVar.setPaused(true);
        }
        setBulletinDelegate(null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        yc4 yc4Var;
        super.onResume();
        fu8 fu8Var = this.Y;
        if (fu8Var != null && (yc4Var = fu8Var.d) != null) {
            yc4Var.setPaused(false);
            this.Y.d.setDialogVisible(false);
        }
        this.Z.setPaused(false);
        setBulletinDelegate(new tz(this, (byte) 18));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        int themedColor = getThemedColor(aje.b5);
        Drawable drawable = this.M;
        if (drawable != null && (drawable != this.G0 || themedColor != this.H0)) {
            this.G0 = drawable;
            this.H0 = themedColor;
            drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        try {
            j3b j3bVar = this.Z;
            if (j3bVar == null || j3bVar.a == null || this.h0 == null) {
                return;
            }
            H0();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Dialog showDialog(Dialog dialog) {
        Dialog showDialog = super.showDialog(dialog);
        I0(showDialog != null);
        return showDialog;
    }

    public final void v0() {
        iu3 iu3Var;
        if (Build.VERSION.SDK_INT < 31 || (iu3Var = this.A0) == null) {
            return;
        }
        this.F0.set(0.0f, (this.fragmentView.getMeasuredHeight() - this.s0.d) - nm.M(132.0f), this.fragmentView.getMeasuredWidth(), nm.M(48.0f) + this.fragmentView.getMeasuredHeight());
        iu3Var.g(1, this.E0);
        iu3Var.e(this.D0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
    }

    public PremiumPreviewFragment() {
        this(0, "link");
    }
}
