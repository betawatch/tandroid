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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class PremiumPreviewFragment extends org.telegram.ui.ActionBar.e implements zu7 {
    public us0 A0;
    public final ArrayList B0;
    public final RectF C0;
    public Drawable D0;
    public int E;
    public int E0;
    public int F;
    public int G;
    public int H;
    public int I;
    public Drawable J;
    public FrameLayout K;
    public FrameLayout L;
    public zs8 M;
    public hu8 N;
    public int O;
    public int P;
    public eh4 Q;
    public final Paint R;
    public LinearGradient S;
    public final Matrix T;
    public final Paint U;
    public tt8 V;
    public o3b W;
    public boolean X;
    public int Y;
    public int Z;
    public hf9 a;
    public boolean a0;
    public final ArrayList b;
    public boolean b0;
    public final ArrayList c;
    public float c0;
    public final ArrayList d;
    public int d0;
    public int e;
    public nt8 e0;
    public vt8 f;
    public ps8 f0;
    public float g0;
    public int h;
    public final boolean h0;
    public final boolean i0;
    public final String j0;
    public boolean k0;
    public final Bitmap l0;
    public final Canvas m0;
    public boolean n;
    public final bt8 n0;
    public final bt8 o0;
    public yv5 p0;
    public boolean q0;
    public int r;
    public float r0;
    public int s;
    public qb4 s0;
    int showAdsRow;
    public int t0;
    public int u0;
    public pt8 v0;
    public int w;
    public zm0 w0;
    public int x;
    public final et3 x0;
    public int y;
    public final sm0 y0;
    public final sm0 z0;

    /* JADX WARN: Multi-variable type inference failed */
    public PremiumPreviewFragment(int i, String str) {
        super(null);
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = new ArrayList();
        boolean z = false;
        this.e = 0;
        this.R = new Paint(1);
        this.T = new Matrix();
        this.U = new Paint(1);
        Bitmap createBitmap = Bitmap.createBitmap(100, 100, Bitmap.Config.ARGB_8888);
        this.l0 = createBitmap;
        this.m0 = new Canvas(createBitmap);
        this.n0 = new bt8(nwb.Ek, nwb.Fk, nwb.Gk, nwb.Hk, null);
        this.p0 = yv5.e;
        bt8 bt8Var = new bt8(nwb.Ak, nwb.Bk, -1, -1, null);
        this.o0 = bt8Var;
        bt8Var.m = true;
        bt8Var.o = 0.0f;
        bt8Var.p = 0.0f;
        bt8Var.q = 1.0f;
        bt8Var.b = 0.0f;
        bt8Var.c = 0.0f;
        ArrayList arrayList = new ArrayList();
        this.B0 = arrayList;
        RectF rectF = new RectF();
        this.C0 = rectF;
        arrayList.add(rectF);
        this.h0 = i;
        if (!nwb.I.o() && i == 1) {
            z = true;
        }
        this.i0 = z;
        this.j0 = str;
        dq4 dq4Var = new dq4(this);
        if (Build.VERSION.SDK_INT >= 31) {
            et3 et3Var = new et3(true);
            this.x0 = et3Var;
            v45 v45Var = new v45(null);
            v45Var.d = et3Var;
            v45Var.e = -3;
            v45Var.f = dq4Var;
            this.y0 = new sm0(v45Var, v45Var, v45Var);
        } else {
            this.x0 = null;
            this.y0 = new sm0(dq4Var, dq4Var, dq4Var);
        }
        this.z0 = new sm0(dq4Var, dq4Var, dq4Var);
    }

    public static void o0(org.telegram.ui.ActionBar.e eVar, vt8 vt8Var, String str, nj0 nj0Var) {
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption;
        String str2;
        TLRPC.TL_help_premiumPromo tL_help_premiumPromo;
        boolean z = o21.a;
        int currentAccount = eVar == null ? njc.t0 : eVar.getCurrentAccount();
        if (xi7.s1(currentAccount).x2()) {
            i5.b(currentAccount);
            return;
        }
        if (vt8Var == null && (tL_help_premiumPromo = dy6.d0(currentAccount).E) != null) {
            ArrayList<TLRPC.TL_premiumSubscriptionOption> arrayList = tL_help_premiumPromo.period_options;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption2 = arrayList.get(i);
                i++;
                TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption3 = tL_premiumSubscriptionOption2;
                int i2 = tL_premiumSubscriptionOption3.months;
                if (i2 == 1) {
                    vt8Var = new vt8(tL_premiumSubscriptionOption3);
                } else if (i2 == 12) {
                    vt8Var = new vt8(tL_premiumSubscriptionOption3);
                    break;
                }
            }
        }
        vt8 vt8Var2 = vt8Var;
        u0();
        if (!o21.b()) {
            xw8 xw8Var = lj0.l;
            if (xw8Var == null || xw8Var.h.isEmpty()) {
                return;
            }
            if (vt8Var2.f == null) {
                vt8Var2.f = lj0.l;
            }
            vt8Var2.a();
            if (vt8Var2.g == null) {
                return;
            }
            lj0.h().p("subs", new zn((Object) eVar, currentAccount, (Object) nj0Var, (Object) vt8Var2, (byte) 8));
            return;
        }
        Activity parentActivity = eVar != null ? eVar.getParentActivity() : LaunchActivity.H1;
        if (parentActivity instanceof LaunchActivity) {
            LaunchActivity launchActivity = (LaunchActivity) parentActivity;
            if (vt8Var2 != null && (tL_premiumSubscriptionOption = vt8Var2.a) != null && (str2 = tL_premiumSubscriptionOption.bot_url) != null) {
                Uri parse = Uri.parse(str2);
                if (parse.getHost().equals("t.me") && !parse.getPath().startsWith("/$") && !parse.getPath().startsWith("/invoice/")) {
                    launchActivity.X0 = true;
                }
                v11.u(launchActivity, vt8Var2.a.bot_url);
                return;
            }
            xi7 s1 = xi7.s1(currentAccount);
            if (TextUtils.isEmpty(s1.n4.P0.f)) {
                if (TextUtils.isEmpty(s1.n4.R0.f)) {
                    return;
                }
                launchActivity.f0(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/$" + s1.n4.R0.f)), null);
                return;
            }
            launchActivity.X0 = true;
            launchActivity.f0(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/" + s1.n4.P0.f + "?start=" + str)), null);
        }
    }

    public static String p0(int i) {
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
            case dv7.S /* 30 */:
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

    public static void q0(int i, ArrayList arrayList, boolean z) {
        xi7 s1 = xi7.s1(i);
        SparseIntArray sparseIntArray = s1.H0;
        if (z) {
            arrayList.add(new ut8(12, R.drawable.filled_premium_status2, kh6.M0(2131746684, null), kh6.M0(2131746683, null)));
            arrayList.add(new ut8(35, R.drawable.premium_tags, kh6.M0(2131746670, null), kh6.M0(2131746669, null)));
            arrayList.add(new ut8(14, R.drawable.filled_premium_camera, kh6.M0(2131746682, null), kh6.M0(2131746681, null)));
        } else {
            arrayList.add(new ut8(29, R.drawable.filled_location, kh6.M0(2131746721, null), kh6.M0(2131746720, null)));
            arrayList.add(new ut8(30, R.drawable.filled_premium_hours, kh6.M0(2131746719, null), kh6.M0(2131746718, null)));
            arrayList.add(new ut8(31, R.drawable.filled_open_message, kh6.M0(2131746717, null), kh6.M0(2131746716, null)));
            arrayList.add(new ut8(32, R.drawable.premium_status, kh6.M0(2131746725, null), kh6.M0(2131746724, null)));
            arrayList.add(new ut8(33, R.drawable.filled_premium_away, kh6.M0(2131746732, null), kh6.M0(2131746731, null)));
            arrayList.add(new ut8(34, R.drawable.filled_premium_bots, kh6.M0(2131746727, null), kh6.M0(2131746726, null)));
            arrayList.add(new ut8(37, R.drawable.filled_premium_chatlink, kh6.M0(2131746730, null), kh6.M0(2131746729, null)));
            arrayList.add(new ut8(36, R.drawable.filled_premium_intro, kh6.M0(2131746723, null), kh6.M0(2131746722, null)));
        }
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((ut8) arrayList.get(i2)).a, -1) == -1) {
                    boolean z2 = o21.a;
                }
            }
        }
        Collections.sort(arrayList, new if7(s1, (byte) 3));
    }

    public static void r0(int i, ArrayList arrayList) {
        xi7 s1 = xi7.s1(i);
        String M0 = kh6.M0(2131746666, null);
        fs fsVar = s1.n4;
        byte b = 4;
        arrayList.add(new ut8(0, R.drawable.msg_premium_limits, M0, kh6.a0(null, null, 2131746665, Integer.valueOf(fsVar.x3.f()), Integer.valueOf(fsVar.l1.f()), Integer.valueOf(fsVar.p1.f()), Integer.valueOf(fsVar.q1.f()), 4)));
        arrayList.add(new ut8(14, R.drawable.msg_filled_stories, kh6.M0(2131746642, null), kh6.a0(null, null, 2131746641, new Object[0])));
        arrayList.add(new ut8(1, R.drawable.msg_premium_uploads, kh6.M0(2131746632, null), kh6.M0(2131746631, null)));
        arrayList.add(new ut8(2, R.drawable.msg_premium_speed, kh6.M0(2131746680, null), kh6.M0(2131746679, null)));
        arrayList.add(new ut8(8, R.drawable.msg_premium_voice, kh6.M0(2131746630, null), kh6.M0(2131746629, null)));
        arrayList.add(new ut8(3, R.drawable.msg_premium_ads, kh6.M0(2131746660, null), kh6.M0(2131746659, null)));
        arrayList.add(new ut8(4, R.drawable.msg_premium_reactions, kh6.M0(2131746650, null), kh6.M0(2131746649, null)));
        arrayList.add(new ut8(5, R.drawable.msg_premium_stickers, kh6.M0(2131746644, null), kh6.M0(2131746643, null)));
        arrayList.add(new ut8(11, R.drawable.msg_premium_emoji, kh6.M0(2131746675, null), kh6.M0(2131746674, null)));
        arrayList.add(new ut8(9, R.drawable.menu_premium_tools, kh6.M0(2131746693, null), kh6.M0(2131746692, null)));
        arrayList.add(new ut8(6, R.drawable.msg_premium_badge, kh6.M0(2131746655, null), kh6.M0(2131746654, null)));
        arrayList.add(new ut8(27, R.drawable.filled_messages_paid, kh6.M0(2131746657, null), kh6.M0(2131746656, null)));
        arrayList.add(new ut8(7, R.drawable.msg_premium_avatar, kh6.M0(2131746690, null), kh6.M0(2131746689, null)));
        arrayList.add(new ut8(24, R.drawable.premium_tags, kh6.M0(2131746639, null), kh6.M0(2131746637, null)));
        arrayList.add(new ut8(10, R.drawable.msg_premium_icons, kh6.M0(2131746688, null), kh6.M0(2131746687, null)));
        arrayList.add(new ut8(12, R.drawable.premium_status, kh6.M0(2131746672, null), kh6.M0(2131746671, null)));
        arrayList.add(new ut8(13, R.drawable.msg_premium_translate, kh6.M0(2131746634, null), kh6.M0(2131746633, null)));
        arrayList.add(new ut8(22, R.drawable.premium_wallpaper, kh6.M0(2131746627, null), kh6.M0(2131746626, null)));
        arrayList.add(new ut8(23, R.drawable.premium_colors, kh6.M0(2131746653, null), kh6.M0(2131746652, null)));
        arrayList.add(new ut8(26, R.drawable.menu_premium_seen, kh6.M0(2131746668, null), kh6.M0(2131746667, null)));
        arrayList.add(new ut8(28, R.drawable.filled_premium_business, kh6.M0(2131743838, null), kh6.M0(2131746685, null)));
        arrayList.add(new ut8(38, R.drawable.menu_premium_effects, kh6.M0(2131746677, null), kh6.M0(2131746676, null)));
        arrayList.add(new ut8(39, R.drawable.msg_premium_icons, kh6.M0(2131746636, null), kh6.M0(2131746635, null)));
        arrayList.add(new ut8(41, R.drawable.filled_sharing_off2_24, kh6.M0(2131746646, null), kh6.M0(2131746645, null)));
        arrayList.add(new ut8(42, R.drawable.premium_ai_editor, kh6.M0(2131746695, null), kh6.M0(2131746694, null)));
        arrayList.add(new ut8(43, R.drawable.premium_rich_editor, kh6.M0(2131746648, null), kh6.M0(2131746647, null)));
        SparseIntArray sparseIntArray = s1.G0;
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((ut8) arrayList.get(i2)).a, -1) == -1) {
                    boolean z = o21.a;
                }
            }
        }
        Collections.sort(arrayList, new if7(s1, b));
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String s0(int i, vt8 vt8Var) {
        String str;
        String e;
        boolean z = o21.a;
        int i2 = 2131744015;
        if (vt8Var != null) {
            if (!o21.b()) {
                vt8Var.a();
                if (vt8Var.g == null) {
                    return kh6.M0(2131748514, null);
                }
            }
            boolean p = njc.h(i).p();
            int i3 = vt8Var.a.months;
            boolean z2 = i3 > 12 && i3 % 12 == 0;
            boolean z3 = i3 == 12;
            String f = z3 ? vt8Var.f() : vt8Var.e();
            if (p) {
                i2 = z3 ? 2131743395 : 2131743396;
            } else {
                if (z3) {
                    if (xi7.s1(i).n4.f3.f) {
                        f = vt8Var.e();
                    } else {
                        f = vt8Var.d();
                    }
                } else if (!z2) {
                    f = vt8Var.e();
                } else {
                    if (!xi7.s1(i).n4.f3.f) {
                        return kh6.a0(null, null, 2131744016, vt8Var.d(), kh6.G(vt8Var.a.months / 12, "Years", new Object[0]));
                    }
                    f = vt8Var.e();
                }
                i2 = 2131744021;
            }
            return kh6.a0(null, null, i2, f);
        }
        if (o21.b()) {
            TLRPC.TL_help_premiumPromo tL_help_premiumPromo = dy6.d0(i).E;
            if (tL_help_premiumPromo == null) {
                return kh6.M0(2131744020, null);
            }
            ArrayList<TLRPC.TL_premiumSubscriptionOption> arrayList = tL_help_premiumPromo.period_options;
            int size = arrayList.size();
            int i4 = 0;
            TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption = null;
            while (true) {
                if (i4 >= size) {
                    break;
                }
                TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption2 = arrayList.get(i4);
                i4++;
                TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption3 = tL_premiumSubscriptionOption2;
                int i5 = tL_premiumSubscriptionOption3.months;
                if (i5 == 12) {
                    tL_premiumSubscriptionOption = tL_premiumSubscriptionOption3;
                    break;
                }
                if (tL_premiumSubscriptionOption == null && i5 == 1) {
                    tL_premiumSubscriptionOption = tL_premiumSubscriptionOption3;
                }
            }
            if (tL_premiumSubscriptionOption == null) {
                return kh6.M0(2131744020, null);
            }
            if (tL_premiumSubscriptionOption.months != 12) {
                e = lj0.h().e(tL_premiumSubscriptionOption.amount, tL_premiumSubscriptionOption.currency);
            } else {
                if (!xi7.s1(i).n4.f3.f) {
                    e = lj0.h().e(tL_premiumSubscriptionOption.amount, tL_premiumSubscriptionOption.currency);
                    return kh6.a0(null, null, i2, e);
                }
                e = lj0.h().e(tL_premiumSubscriptionOption.amount / 12, tL_premiumSubscriptionOption.currency);
            }
            i2 = 2131744021;
            return kh6.a0(null, null, i2, e);
        }
        xw8 xw8Var = lj0.l;
        if (xw8Var != null) {
            ArrayList arrayList2 = xw8Var.h;
            if (!arrayList2.isEmpty()) {
                ArrayList arrayList3 = ((ww8) arrayList2.get(0)).b.b;
                int size2 = arrayList3.size();
                int i6 = 0;
                str = null;
                while (true) {
                    if (i6 >= size2) {
                        break;
                    }
                    Object obj = arrayList3.get(i6);
                    i6++;
                    vw8 vw8Var = (vw8) obj;
                    if (vw8Var.d.equals("P1M")) {
                        str = vw8Var.a;
                    } else if (vw8Var.d.equals("P1Y")) {
                        if (xi7.s1(i).n4.f3.f) {
                            lj0.h();
                            str = lj0.f(vw8Var.c, 6, vw8Var.b / 12, false);
                        } else {
                            lj0.h();
                            str = lj0.f(vw8Var.c, 6, vw8Var.b, false);
                        }
                    }
                }
                i2 = 2131744021;
                return str != null ? kh6.M0(2131748514, null) : kh6.a0(null, null, i2, str);
            }
        }
        str = null;
        i2 = 2131744021;
        if (str != null) {
        }
    }

    public static void u0() {
        TLRPC.TL_help_saveAppLog tL_help_saveAppLog = new TLRPC.TL_help_saveAppLog();
        TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
        tL_inputAppEvent.time = ConnectionsManager.getInstance(njc.t0).getCurrentTime();
        tL_inputAppEvent.type = "premium.promo_screen_accept";
        tL_inputAppEvent.data = new TLRPC.TL_jsonNull();
        tL_help_saveAppLog.events.add(tL_inputAppEvent);
        ConnectionsManager.getInstance(njc.t0).sendRequest(tL_help_saveAppLog, new wg2((byte) 0));
    }

    public static void v0(int i, int i2) {
        TLRPC.TL_help_saveAppLog tL_help_saveAppLog = new TLRPC.TL_help_saveAppLog();
        TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
        tL_inputAppEvent.time = ConnectionsManager.getInstance(i).getCurrentTime();
        tL_inputAppEvent.type = "premium.promo_screen_tap";
        TLRPC.TL_jsonObject tL_jsonObject = new TLRPC.TL_jsonObject();
        tL_inputAppEvent.data = tL_jsonObject;
        TLRPC.TL_jsonObjectValue tL_jsonObjectValue = new TLRPC.TL_jsonObjectValue();
        String p0 = p0(i2);
        if (p0 != null) {
            TLRPC.TL_jsonString tL_jsonString = new TLRPC.TL_jsonString();
            tL_jsonString.value = p0;
            tL_jsonObjectValue.value = tL_jsonString;
        } else {
            tL_jsonObjectValue.value = new TLRPC.TL_jsonNull();
        }
        tL_jsonObjectValue.key = "item";
        tL_jsonObject.value.add(tL_jsonObjectValue);
        tL_help_saveAppLog.events.add(tL_inputAppEvent);
        ConnectionsManager.getInstance(i).sendRequest(tL_help_saveAppLog, new wg2((byte) 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void w0(String str) {
        TLRPC.TL_jsonNull tL_jsonNull;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(njc.t0);
        TLRPC.TL_help_saveAppLog tL_help_saveAppLog = new TLRPC.TL_help_saveAppLog();
        TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
        tL_inputAppEvent.time = connectionsManager.getCurrentTime();
        tL_inputAppEvent.type = "premium.promo_screen_show";
        TLRPC.TL_jsonObject tL_jsonObject = new TLRPC.TL_jsonObject();
        tL_inputAppEvent.data = tL_jsonObject;
        TLRPC.TL_jsonObjectValue tL_jsonObjectValue = new TLRPC.TL_jsonObjectValue();
        if (str != null) {
            TLRPC.TL_jsonString tL_jsonString = new TLRPC.TL_jsonString();
            tL_jsonString.value = str;
            tL_jsonNull = tL_jsonString;
        } else {
            tL_jsonNull = new TLRPC.TL_jsonNull();
        }
        tL_jsonObjectValue.key = "source";
        tL_jsonObjectValue.value = tL_jsonNull;
        tL_jsonObject.value.add(tL_jsonObjectValue);
        tL_help_saveAppLog.events.add(tL_inputAppEvent);
        connectionsManager.sendRequest(tL_help_saveAppLog, new wg2((byte) 0));
    }

    public final void A0(boolean z) {
        qb4 qb4Var;
        if (z != this.a0) {
            this.a0 = z;
            tt8 tt8Var = this.V;
            if (tt8Var != null && (qb4Var = tt8Var.d) != null) {
                qb4Var.setDialogVisible(z);
            }
            this.W.setPaused(z);
            this.e0.invalidate();
        }
    }

    public final void B0() {
        vt8 vt8Var;
        this.y = -1;
        this.F = -1;
        this.s = -1;
        this.w = -1;
        this.x = -1;
        this.H = -1;
        this.showAdsRow = -1;
        this.I = -1;
        this.h = 1;
        this.n = true;
        int size = this.b.size() + 1;
        this.h = size;
        this.r = size;
        boolean z = this.h0;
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
        this.E = i4;
        this.h = i4 + 2;
        this.G = i4 + 1;
        if (z && getUserConfig().p()) {
            int i5 = this.h;
            this.H = i5;
            this.showAdsRow = i5 + 1;
            this.h = i5 + 3;
            this.I = i5 + 2;
        }
        bm.W3(this.K, (getUserConfig().p() && ((vt8Var = this.f) == null || vt8Var.a.months >= ((vt8) this.d.get(this.e)).a.months || this.q0)) ? false : true, 1.0f, true, false);
        int M = this.K.getVisibility() == 0 ? bm.M(64.0f) : 0;
        eh4 eh4Var = this.Q;
        eh4Var.M = (this.Y + M) - bm.M(16.0f);
        eh4Var.o1();
        this.Q.S = M;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        qb4 qb4Var;
        tt8 tt8Var = this.V;
        return tt8Var == null || (qb4Var = tt8Var.d) == null || !qb4Var.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 6;
        this.A0 = new us0(this, b);
        byte b2 = 1;
        this.hasOwnBackground = true;
        byte b3 = 0;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(28.0f), new int[]{1308622847, 0, 452984831}, new float[]{0.0f, 0.5f, 1.0f}, tileMode);
        Paint paint = this.R;
        paint.setShader(linearGradient);
        paint.setStyle(Paint.Style.STROKE);
        int x0 = nwb.x0(null, nwb.Dk, false);
        int x02 = nwb.x0(null, nwb.Ck, false);
        int i = nwb.Bk;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, 100.0f, new int[]{x0, x02, nwb.x0(null, i, false), nwb.x0(null, nwb.Ak, false), nwb.x0(null, nwb.zk, false)}, new float[]{0.0f, 0.32f, 0.5f, 0.7f, 1.0f}, tileMode);
        this.S = linearGradient2;
        linearGradient2.setLocalMatrix(this.T);
        this.U.setShader(this.S);
        this.M = new zs8(context, null);
        this.N = new hu8(context);
        ArrayList arrayList = this.b;
        arrayList.clear();
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        int i2 = this.currentAccount;
        boolean z = this.h0;
        if (z) {
            q0(i2, arrayList, false);
            q0(this.currentAccount, arrayList2, true);
            i99.f(this.currentAccount).h();
            if (getUserConfig().p()) {
                TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
                dy6.d0(this.currentAccount).n0(tL_inputStickerSetShortName, false);
                h51.a(this.currentAccount).c(null);
                if (getMessagesController().O0.isEmpty()) {
                    getMessagesController().l3();
                }
                a61 d = a61.d(this.currentAccount);
                if (!d.d) {
                    d.e(true, false);
                }
            }
        } else {
            r0(i2, arrayList);
        }
        Rect rect = new Rect();
        Drawable e = k10.e(context, R.drawable.sheet_shadow_round);
        this.J = e;
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(nwb.h5), PorterDuff.Mode.MULTIPLY));
        this.J.getPadding(rect);
        this.Y = bm.m;
        this.e0 = new nt8(this, context);
        prc prcVar = new prc(this.e0);
        nt8 nt8Var = this.e0;
        sm0 sm0Var = this.y0;
        sm0Var.h = prcVar;
        sm0Var.i = nt8Var;
        prc prcVar2 = new prc(this.e0);
        nt8 nt8Var2 = this.e0;
        sm0 sm0Var2 = this.z0;
        sm0Var2.h = prcVar2;
        sm0Var2.i = nt8Var2;
        hf9 hf9Var = new hf9(context, null);
        this.a = hf9Var;
        hf9Var.setClipToOutline(true);
        this.a.setOutlineProvider(new km0(this, (byte) 7));
        this.a.H0(new mt8(this, b3));
        this.a.setCaptureSectionsDecoratorAllowed(true);
        this.a.setLegacySections(true);
        this.a.setSections(true);
        this.a.setClipToPadding(false);
        hf9 hf9Var2 = this.a;
        eh4 eh4Var = new eh4((bm.M(68.0f) + this.Y) - bm.M(16.0f), this.a);
        this.Q = eh4Var;
        hf9Var2.setLayoutManager(eh4Var);
        this.Q.R = true;
        this.a.setAdapter(new b0(this));
        this.a.j(new no7(this, b));
        this.V = new tt8(this, context);
        o3b o3bVar = new o3b(context);
        this.W = o3bVar;
        o3bVar.c();
        if (z) {
            o3b o3bVar2 = this.W;
            if (this.i0) {
                n3b n3bVar = o3bVar2.a;
                n3bVar.q = true;
                n3bVar.J = false;
                n3bVar.H = true;
                n3bVar.I = true;
                n3bVar.k = bm.M(-14.0f);
                n3b n3bVar2 = this.W.a;
                n3bVar2.x = (short) 2000;
                n3bVar2.y = (short) 3000;
                n3bVar2.r = (byte) 16;
                n3bVar2.G = false;
                n3bVar2.N = 28;
                n3bVar2.P = i;
            } else {
                n3b n3bVar3 = o3bVar2.a;
                n3bVar3.I = true;
                n3bVar3.k = bm.M(28.0f);
                n3b n3bVar4 = this.W.a;
                n3bVar4.x = (short) 2000;
                n3bVar4.y = (short) 3000;
                n3bVar4.r = (byte) 16;
                n3bVar4.G = false;
                n3bVar4.N = 28;
            }
        }
        this.V.d.setStarParticlesView(this.W);
        this.e0.addView(this.W, k1f.c(-2.0f, -1));
        this.e0.addView(this.V, k1f.c(-2.0f, -1));
        this.a.setOnItemClickListener(new lk4(this, (byte) 22));
        this.e0.addView(this.a, k1f.d(-1, -1.0f, dv7.D1, 0.0f, 0.0f, 0.0f, -48.0f));
        this.L = new FrameLayout(context);
        ps8 ps8Var = new ps8(getResourceProvider(), context, false);
        this.f0 = ps8Var;
        ps8Var.L = true;
        ps8Var.setClickable(false);
        ps8Var.w.setClickable(false);
        ps8Var.setStateListAnimator(null);
        y0(false);
        this.K = new FrameLayout(context);
        this.L.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        this.L.addView(this.f0, k1f.c(-1.0f, -1));
        FrameLayout frameLayout = this.L;
        qm0 c = sm0Var.c(frameLayout, null, false);
        c.q(v2e.j(this.resourceProvider));
        c.s(bm.M(28.0f));
        c.r(bm.M(5.0f));
        frameLayout.setBackground(c);
        w7f.b(this.L, 0.02f, 1.5f);
        this.K.addView(this.L, k1f.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        zm0 zm0Var = new zm0(sm0Var.c(this.K, null, false));
        zm0Var.b(bm.M(40.0f), false);
        this.w0 = new zm0(sm0Var.c(this.e0, null, false));
        this.K.setBackground(zm0Var);
        if (getUserConfig().o()) {
            this.e0.addView(this.K, k1f.e(-1, -2, 80));
        }
        this.fragmentView = this.e0;
        this.actionBar.setBackground(null);
        this.actionBar.setCastShadows(false);
        jq5 jq5Var = this.parentLayout;
        if (jq5Var == null || !((ActionBarLayout) jq5Var).U0) {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.actionBar.setAddToContainer(false);
        this.actionBar.setActionBarMenuOnItemClick(new rx5(this, (byte) 27));
        this.actionBar.setForceSkipTouches(true);
        this.e0.addView(this.actionBar, k1f.e(-1, -2, 48));
        z0();
        B0();
        this.V.d.m(200L);
        if (this.q0) {
            bm.g3(new mt8(this, b2), 400L);
        }
        dy6.d0(this.currentAccount).q1();
        w0(this.j0);
        View view = this.fragmentView;
        p68 p68Var = new p68((Object) this, (byte) 15);
        WeakHashMap weakHashMap = aqc.a;
        spc.i(view, p68Var);
        return this.fragmentView;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = dv7.o5;
        int i4 = dv7.l5;
        if (i == i3 || i == i4) {
            y0(false);
            this.V.a();
        }
        if (i == dv7.k5 || i == i4) {
            this.V.b();
            this.V.a();
            B0();
            this.a.getAdapter().f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final vv3 getEdgeToEdgeSupportMode() {
        return vv3.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return o8f.a(new c20(this, (byte) 14), nwb.Ak, nwb.Bk, nwb.Ck, nwb.Dk, nwb.Ek, nwb.Fk, nwb.Gk, nwb.Hk, nwb.Ik, nwb.Kk, nwb.Lk, nwb.Jk, nwb.Ok);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isActionBarCrossfadeEnabled() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return this.i0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return true;
    }

    public final void n0() {
        et3 et3Var;
        if (Build.VERSION.SDK_INT < 31 || (et3Var = this.x0) == null) {
            return;
        }
        this.C0.set(0.0f, (this.fragmentView.getMeasuredHeight() - this.p0.d) - bm.M(132.0f), this.fragmentView.getMeasuredWidth(), bm.M(48.0f) + this.fragmentView.getMeasuredHeight());
        et3Var.g(1, this.B0);
        et3Var.e(this.A0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        A0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        if (getMessagesController().N3()) {
            return false;
        }
        dv7.e().b(this, dv7.o5);
        dv7.e().b(this, dv7.k5);
        getNotificationCenter().b(this, dv7.l5);
        if (getMediaDataController().E != null) {
            ArrayList<TLRPC.Document> arrayList = getMediaDataController().E.videos;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.Document document = arrayList.get(i);
                i++;
                hf4.H(this.currentAccount).Z(document, getMediaDataController().E, 3, 0);
            }
        }
        if (this.h0) {
            l1c.b(this.currentAccount).g();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        dv7.e().n(this, dv7.o5);
        dv7.e().n(this, dv7.k5);
        getNotificationCenter().n(this, dv7.l5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        qb4 qb4Var;
        super.onPause();
        tt8 tt8Var = this.V;
        if (tt8Var != null && (qb4Var = tt8Var.d) != null) {
            qb4Var.setDialogVisible(true);
        }
        o3b o3bVar = this.W;
        if (o3bVar != null) {
            o3bVar.setPaused(true);
        }
        setBulletinDelegate(null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        qb4 qb4Var;
        super.onResume();
        tt8 tt8Var = this.V;
        if (tt8Var != null && (qb4Var = tt8Var.d) != null) {
            qb4Var.setPaused(false);
            this.V.d.setDialogVisible(false);
        }
        this.W.setPaused(false);
        setBulletinDelegate(new ez(this, (byte) 16));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        int themedColor = getThemedColor(nwb.h5);
        Drawable drawable = this.J;
        if (drawable != null && (drawable != this.D0 || themedColor != this.E0)) {
            this.D0 = drawable;
            this.E0 = themedColor;
            drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        try {
            o3b o3bVar = this.W;
            if (o3bVar == null || o3bVar.a == null || this.e0 == null) {
                return;
            }
            z0();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Dialog showDialog(Dialog dialog) {
        Dialog showDialog = super.showDialog(dialog);
        A0(showDialog != null);
        return showDialog;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x024e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t0(int i, View view) {
        vt8 vt8Var;
        om omVar;
        zs8 zs8Var;
        int i2;
        int i3;
        if (getUserConfig().o()) {
            if (i == this.showAdsRow) {
                TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
                if (Y1 != null) {
                    gtb gtbVar = (gtb) view;
                    gtbVar.setChecked(!gtbVar.d());
                    Y1.sponsored_enabled = gtbVar.d();
                    TL_account.toggleSponsoredMessages togglesponsoredmessages = new TL_account.toggleSponsoredMessages();
                    togglesponsoredmessages.enabled = Y1.sponsored_enabled;
                    getConnectionsManager().sendRequest(togglesponsoredmessages, new z65(this, (byte) 20));
                    getMessagesStorage().m2(Y1, false);
                    return;
                }
                return;
            }
            if (view instanceof zs8) {
                zs8 zs8Var2 = (zs8) view;
                boolean z = this.h0;
                if (!z || !getUserConfig().p()) {
                    v0(this.currentAccount, zs8Var2.f.a);
                    int i4 = this.e;
                    if (i4 >= 0) {
                        ArrayList arrayList = this.d;
                        if (i4 < arrayList.size()) {
                            vt8Var = (vt8) arrayList.get(this.e);
                            showDialog(new ys8(this, getParentActivity(), this.currentAccount, z, zs8Var2.f.a, false, vt8Var));
                            return;
                        }
                    }
                    vt8Var = null;
                    showDialog(new ys8(this, getParentActivity(), this.currentAccount, z, zs8Var2.f.a, false, vt8Var));
                    return;
                }
                byte b = zs8Var2.f.a;
                if (b == 29) {
                    presentFragment(new pi6());
                    return;
                }
                if (b == 32) {
                    presentFragment(new db5());
                    return;
                }
                if (b == 33) {
                    le0 le0Var = new le0(null);
                    le0Var.f = -4;
                    presentFragment(le0Var);
                    return;
                }
                if (b == 30) {
                    presentFragment(new n18());
                    return;
                }
                if (b == 34) {
                    presentFragment(new ki2());
                    return;
                }
                if (b == 31) {
                    presentFragment(new e99());
                    return;
                }
                if (b == 14) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("dialog_id", njc.h(this.currentAccount).e());
                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                    presentFragment(new as6(bundle, null));
                    return;
                }
                if (b != 12) {
                    if (b == 35) {
                        FiltersSetupActivity filtersSetupActivity = new FiltersSetupActivity();
                        filtersSetupActivity.f = true;
                        presentFragment(filtersSetupActivity);
                        return;
                    } else if (b == 36) {
                        presentFragment(new p51());
                        return;
                    } else {
                        if (b == 37) {
                            presentFragment(new w51());
                            return;
                        }
                        return;
                    }
                }
                Long i5 = bkc.i(getUserConfig().f());
                lg7 lg7Var = new lg7(this, zs8Var2, (byte) 8);
                if (this.v0 == null) {
                    c9a[] c9aVarArr = new c9a[1];
                    boolean z2 = ((float) (zs8Var2.getHeight() + zs8Var2.getTop())) > ((float) this.a.getMeasuredHeight()) / 2.0f;
                    float M = bm.M(330.0f);
                    Point point = bm.q;
                    int min = (int) Math.min(M, point.y * 0.75f);
                    int min2 = (int) Math.min(bm.M(324.0f), point.x * 0.95f);
                    om omVar2 = zs8Var2.h;
                    if (omVar2 != null) {
                        Drawable[] drawableArr = omVar2.f;
                        Drawable drawable = drawableArr[1];
                        if (drawable != null) {
                            if (drawable instanceof qm) {
                                ((qm) drawable).n(omVar2);
                            }
                            drawableArr[1] = null;
                        }
                        om omVar3 = zs8Var2.h;
                        if (omVar3 != null) {
                            omVar3.f();
                            zs8Var2.c();
                            Rect rect = bm.Q;
                            rect.set(zs8Var2.h.getBounds());
                            int M2 = z2 ? (bm.M(12.0f) + (-rect.centerY())) - min : (-(zs8Var2.getHeight() - rect.centerY())) - bm.M(16.0f);
                            i3 = rect.centerX() - (point.x - min2);
                            omVar = omVar3;
                            i2 = M2;
                        } else {
                            omVar = omVar3;
                            i2 = 0;
                            i3 = 0;
                        }
                        zs8Var = zs8Var2;
                    } else {
                        omVar = null;
                        zs8Var = null;
                        i2 = 0;
                        i3 = 0;
                    }
                    int i6 = i2;
                    ot8 ot8Var = new ot8(this, this, getParentActivity(), Integer.valueOf(i3), z2 ? 12 : 0, getResourceProvider(), z2 ? 24 : 16, lg7Var, c9aVarArr);
                    ot8Var.h1 = true;
                    ot8Var.setSelected(i5);
                    ot8Var.setSaveState(3);
                    ot8Var.y(omVar, zs8Var);
                    pt8 pt8Var = new pt8(this, ot8Var);
                    this.v0 = pt8Var;
                    c9aVarArr[0] = pt8Var;
                    pt8Var.showAsDropDown(zs8Var2, 0, i6, 53);
                    c9aVarArr[0].a();
                }
            }
        }
    }

    public final void x0() {
        tt8 tt8Var;
        if (this.e0.getMeasuredWidth() == 0 || this.e0.getMeasuredHeight() == 0 || (tt8Var = this.V) == null || tt8Var.d == null) {
            return;
        }
        if (!this.i0) {
            int measuredWidth = this.e0.getMeasuredWidth();
            int measuredHeight = this.e0.getMeasuredHeight();
            bt8 bt8Var = this.n0;
            bt8Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
            Canvas canvas = this.m0;
            canvas.save();
            canvas.scale(100.0f / this.e0.getMeasuredWidth(), 100.0f / this.e0.getMeasuredHeight());
            canvas.drawRect(0.0f, 0.0f, this.e0.getMeasuredWidth(), this.e0.getMeasuredHeight(), bt8Var.f);
            canvas.restore();
            this.V.d.setBackgroundBitmap(this.l0);
            return;
        }
        int f = vo2.f(0.5f, getThemedColor(nwb.Bk), getThemedColor(nwb.h5));
        qb4 qb4Var = this.s0;
        qb4 qb4Var2 = this.V.d;
        if (qb4Var == qb4Var2 && this.t0 == f) {
            return;
        }
        this.s0 = qb4Var2;
        this.t0 = f;
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        new Canvas(createBitmap).drawColor(f);
        this.V.d.setBackgroundBitmap(createBitmap);
    }

    public final void y0(boolean z) {
        if (this.f0 != null) {
            boolean p = getUserConfig().p();
            ArrayList arrayList = this.d;
            if (!p || this.f == null || this.e >= arrayList.size() || ((vt8) arrayList.get(this.e)).a.months >= this.f.a.months) {
                if (kh6.a0) {
                    z = false;
                }
                if (!o21.b() && (!lj0.h().j() || arrayList.isEmpty() || this.e >= arrayList.size() || ((vt8) arrayList.get(this.e)).f == null)) {
                    this.f0.b(kh6.M0(2131748514, null), null, z);
                    this.L.setOnClickListener(new g20((byte) 1));
                    this.f0.setFlickerDisabled(true);
                } else {
                    if (arrayList.isEmpty() || this.e >= arrayList.size()) {
                        return;
                    }
                    this.f0.b(s0(this.currentAccount, (vt8) arrayList.get(this.e)), null, z);
                    this.L.setOnClickListener(new sc7(this, (byte) 28));
                    this.f0.setFlickerDisabled(false);
                }
            }
        }
    }

    public final void z0() {
        jw4 jw4Var;
        if (this.V == null || this.actionBar == null) {
            return;
        }
        boolean z = this.i0;
        int x0 = nwb.x0(null, z ? nwb.G6 : nwb.Ik, false);
        if (x0 != this.u0) {
            this.u0 = x0;
            this.actionBar.L(x0, true);
            this.actionBar.L(x0, false);
        }
        int i = nwb.Ik;
        int o = vo2.o(nwb.x0(null, i, false), 60);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar.q0 != o) {
            aVar.K(o, false);
        }
        this.W.a.g();
        tt8 tt8Var = this.V;
        if (tt8Var != null) {
            tt8Var.a.setTextColor(nwb.x0(null, z ? nwb.G6 : i, false));
            TextView textView = this.V.b;
            if (z) {
                i = nwb.G6;
            }
            textView.setTextColor(nwb.x0(null, i, false));
            qb4 qb4Var = this.V.d;
            if (qb4Var != null && (jw4Var = qb4Var.b) != null) {
                if (z) {
                    jw4Var.z = nwb.Mk;
                    jw4Var.A = nwb.Nk;
                }
                jw4Var.b();
            }
        }
        x0();
    }

    public PremiumPreviewFragment() {
        this(0, "link");
    }
}
