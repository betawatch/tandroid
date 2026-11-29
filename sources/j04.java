// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class j04 {
    public static final int[] h = {brb.ra, brb.rb, brb.Fi, brb.Ee, brb.Fe, brb.Ge, brb.He, brb.Ie};
    public boolean a;
    public boolean b;
    public fsb c;
    public TLRPC.ChatTheme d;
    public String e;
    public final ArrayList f;
    public final int g;

    public j04(int i, TLRPC.TL_theme tL_theme) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        String str = tL_theme.emoticon;
        this.e = str;
        this.c = new fsb(str, null);
        this.d = TLRPC.ChatTheme.ofEmoticon(str);
        i04 i04Var = new i04();
        i04Var.b = tL_theme;
        i04Var.d = 0;
        arrayList.add(i04Var);
        i04 i04Var2 = new i04();
        i04Var2.b = tL_theme;
        i04Var2.d = 1;
        arrayList.add(i04Var2);
    }

    public static j04 a(int i) {
        j04 j04Var = new j04(i);
        j04Var.e = "❌";
        j04Var.c = fsb.d("❌");
        j04Var.d = TLRPC.ChatTheme.ofEmoticon("❌");
        j04Var.b = true;
        i04 i04Var = new i04();
        i04Var.a = d(true);
        ArrayList arrayList = j04Var.f;
        arrayList.add(i04Var);
        i04 i04Var2 = new i04();
        i04Var2.a = d(false);
        arrayList.add(i04Var2);
        return j04Var;
    }

    public static j04 b(int i) {
        j04 j04Var = new j04(i);
        j04Var.e = "🏠";
        j04Var.c = fsb.d("🏠");
        j04Var.d = TLRPC.ChatTheme.ofEmoticon(j04Var.e);
        i04 i04Var = new i04();
        i04Var.a = brb.O0("Blue");
        i04Var.e = 99;
        ArrayList arrayList = j04Var.f;
        arrayList.add(i04Var);
        i04 i04Var2 = new i04();
        i04Var2.a = brb.O0("Day");
        i04Var2.e = 9;
        arrayList.add(i04Var2);
        i04 i04Var3 = new i04();
        i04Var3.a = brb.O0("Night");
        i04Var3.e = 0;
        arrayList.add(i04Var3);
        i04 i04Var4 = new i04();
        i04Var4.a = brb.O0("Dark Blue");
        i04Var4.e = 0;
        arrayList.add(i04Var4);
        return j04Var;
    }

    public static j04 c(int i, TLRPC.TL_theme tL_theme) {
        j04 j04Var = new j04(i);
        String str = tL_theme.emoticon;
        j04Var.e = str;
        j04Var.c = new fsb(str, null);
        j04Var.d = TLRPC.ChatTheme.ofEmoticon(str);
        for (int i2 = 0; i2 < tL_theme.settings.size(); i2++) {
            i04 i04Var = new i04();
            i04Var.b = tL_theme;
            i04Var.d = i2;
            j04Var.f.add(i04Var);
        }
        return j04Var;
    }

    public static arb d(boolean z) {
        arb B0 = z ? brb.J : brb.B0();
        if (z != B0.o()) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
            B0 = brb.O0(z ? sharedPreferences.getString("lastDarkTheme", "Dark Blue") : sharedPreferences.getString("lastDayTheme", "Blue"));
            if (B0 == null) {
                B0 = brb.O0(z ? "Dark Blue" : "Blue");
            }
        }
        return new arb(B0);
    }

    public static int f(SparseIntArray sparseIntArray, int i) {
        if (sparseIntArray == null) {
            return brb.D0(i);
        }
        try {
            int indexOfKey = sparseIntArray.indexOfKey(i);
            if (indexOfKey >= 0) {
                return sparseIntArray.valueAt(indexOfKey);
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
        return brb.D0(i);
    }

    public static void o(int i, long j, rfc rfcVar, TLRPC.WallPaper wallPaper) {
        if (wallPaper.pattern) {
            hm.c3(new nl3(i, qyc.b(wallPaper), !TextUtils.isEmpty(wallPaper.slug), wallPaper, new p72(rfcVar, (byte) 1)));
        } else {
            gg2.e(i);
            gg2.s.c(new ju(j, (Object) new qu0(i, j, rfcVar, wallPaper), (byte) 9));
        }
    }

    public static void q(arb arbVar, int i) {
        String str;
        String str2;
        SparseArray sparseArray;
        zqb zqbVar;
        if (arbVar != null) {
            if (i < 0 || (sparseArray = arbVar.b0) == null || !((zqbVar = (zqb) sparseArray.get(i)) == null || zqbVar.z)) {
                if (arbVar.k().equals("Blue") && i == 99) {
                    return;
                }
                if (arbVar.k().equals("Day") && i == 9) {
                    return;
                }
                if (arbVar.k().equals("Night") && i == 0) {
                    return;
                }
                if (arbVar.k().equals("Dark Blue") && i == 0) {
                    return;
                }
                if (arbVar.o()) {
                    str = "lastDarkCustomTheme";
                    str2 = "lastDarkCustomThemeAccentId";
                } else {
                    str = "lastDayCustomTheme";
                    str2 = "lastDayCustomThemeAccentId";
                }
                a.b.getSharedPreferences("themeconfig", 0).edit().putString(str, arbVar.k()).putInt(str2, i).apply();
            }
        }
    }

    public final TLRPC.Document e() {
        TLRPC.ChatTheme chatTheme = this.d;
        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            return cwb.e(((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift);
        }
        if (chatTheme instanceof TLRPC.TL_chatTheme) {
            return iu6.d0(this.g).V(((TLRPC.TL_chatTheme) this.d).emoticon);
        }
        return null;
    }

    public final SparseIntArray g(int i, int i2) {
        zqb zqbVar;
        SparseIntArray R0;
        int indexOfKey;
        arb arbVar;
        zqb zqbVar2;
        ArrayList arrayList = this.f;
        SparseIntArray sparseIntArray = ((i04) arrayList.get(i2)).f;
        if (sparseIntArray != null) {
            return sparseIntArray;
        }
        arb i3 = i(i2);
        if (i3 == null) {
            int i4 = ((i04) arrayList.get(i2)).d;
            bn5 bn5Var = (bn5) arrayList.get(i2);
            TLRPC.TL_theme tL_theme = ((i04) arrayList.get(i2)).b;
            arb O0 = bn5Var != null ? brb.O0(brb.q0(((i04) bn5Var).b(i4))) : brb.O0("Blue");
            if (O0 != null) {
                arb arbVar2 = new arb(O0);
                if (bn5Var != null) {
                    i04 i04Var = (i04) bn5Var;
                    zqbVar2 = arbVar2.c(i04Var.a(), i04Var.b(i4), tL_theme, i, true);
                } else {
                    zqbVar2 = null;
                }
                if (zqbVar2 != null) {
                    arbVar2.u(zqbVar2.a);
                }
                zqbVar = zqbVar2;
                i3 = arbVar2;
            }
            zqbVar = null;
        } else {
            SparseArray sparseArray = i3.b0;
            if (sparseArray != null) {
                zqbVar = (zqb) sparseArray.get(((i04) arrayList.get(i2)).e);
            }
            zqbVar = null;
        }
        if (i3 == null) {
            return sparseIntArray;
        }
        String[] strArr = new String[1];
        if (i3.b != null) {
            R0 = brb.R0(new File(i3.b), null, strArr);
        } else {
            String str = i3.d;
            R0 = str != null ? brb.R0(null, str, strArr) : new SparseIntArray();
        }
        int i5 = 0;
        ((i04) arrayList.get(i2)).g = strArr[0];
        if (zqbVar != null) {
            SparseIntArray clone = R0.clone();
            zqbVar.d(R0, clone);
            fsb fsbVar = this.c;
            if (fsbVar != null && !TextUtils.isEmpty(fsbVar.b) && (arbVar = zqbVar.b) != null && arbVar.b == null && !arbVar.o()) {
                zqb.g(clone);
            }
            R0 = clone;
        }
        SparseIntArray sparseIntArray2 = brb.im;
        SparseIntArray sparseIntArray3 = new SparseIntArray();
        ((i04) arrayList.get(i2)).f = sparseIntArray3;
        while (true) {
            try {
                int[] iArr = h;
                if (i5 >= iArr.length) {
                    return sparseIntArray3;
                }
                int i6 = iArr[i5];
                int indexOfKey2 = R0.indexOfKey(i6);
                if (indexOfKey2 >= 0) {
                    sparseIntArray3.put(i6, R0.valueAt(indexOfKey2));
                } else {
                    int i7 = sparseIntArray2.get(i6, -1);
                    if (i7 >= 0 && (indexOfKey = R0.indexOfKey(i7)) >= 0) {
                        sparseIntArray3.put(i6, R0.valueAt(indexOfKey));
                    }
                }
                i5++;
            } catch (Exception e) {
                fd4.g(e, true);
                return sparseIntArray3;
            }
        }
    }

    public final long h(int i) {
        return ((i04) this.f.get(i)).a();
    }

    public final arb i(int i) {
        return ((i04) this.f.get(i)).a;
    }

    public final TLRPC.WallPaper j(int i) {
        i04 i04Var = (i04) this.f.get(i);
        TLRPC.ThemeSettings b = i04Var.b(i04Var.d);
        if (b != null) {
            return b.wallpaper;
        }
        return null;
    }

    public final void k() {
        g(0, 0);
        g(0, 1);
    }

    public final boolean l() {
        return this.a || this.b;
    }

    public final void m(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f;
            if (i2 >= arrayList.size()) {
                return;
            }
            if (arrayList.get(i2) != null) {
                SparseIntArray g = g(i, i2);
                ((i04) arrayList.get(i2)).h = f(g, brb.ra);
                ((i04) arrayList.get(i2)).i = f(g, brb.rb);
                ((i04) arrayList.get(i2)).j = f(g, brb.Fi);
                ((i04) arrayList.get(i2)).k = g.get(brb.Ee, 0);
                ((i04) arrayList.get(i2)).l = g.get(brb.Fe, 0);
                ((i04) arrayList.get(i2)).m = g.get(brb.Ge, 0);
                ((i04) arrayList.get(i2)).n = g.get(brb.He, 0);
                i04 i04Var = (i04) arrayList.get(i2);
                g.get(brb.Ie, 0);
                i04Var.getClass();
                if (((i04) arrayList.get(i2)).a != null && ((i04) arrayList.get(i2)).a.k().equals("Blue")) {
                    if ((((i04) arrayList.get(i2)).e >= 0 ? ((i04) arrayList.get(i2)).e : ((i04) arrayList.get(i2)).a.Z) == 99) {
                        ((i04) arrayList.get(i2)).k = -2368069;
                        ((i04) arrayList.get(i2)).l = -9722489;
                        ((i04) arrayList.get(i2)).m = -2762611;
                        ((i04) arrayList.get(i2)).n = -7817084;
                    }
                }
            }
            i2++;
        }
    }

    public final void n(int i, ResultCallback resultCallback) {
        TLRPC.WallPaper j = j(i);
        if (j == null) {
            if (resultCallback != null) {
                resultCallback.onComplete(null);
            }
        } else {
            long h2 = h(i);
            o(this.g, j.id, new h04(resultCallback, h2, (byte) 0), j);
        }
    }

    public final void p(int i, ResultCallback resultCallback) {
        TLRPC.WallPaper j = j(i);
        if (j == null) {
            if (resultCallback != null) {
                resultCallback.onComplete(null);
                return;
            }
            return;
        }
        long h2 = h(i);
        if (h2 == 0) {
            if (resultCallback != null) {
                resultCallback.onComplete(null);
                return;
            }
            return;
        }
        Bitmap bitmap = (Bitmap) gg2.e(this.g).a.get(Long.valueOf(h2));
        if (bitmap == null) {
            bitmap = g6f.b("thumb_" + h2);
        }
        if (bitmap != null) {
            if (resultCallback != null) {
                resultCallback.onComplete(new Pair(Long.valueOf(h2), bitmap));
                return;
            }
            return;
        }
        TLRPC.Document document = j.document;
        if (document == null) {
            if (resultCallback != null) {
                resultCallback.onComplete(new Pair(Long.valueOf(h2), null));
            }
        } else {
            ep5 c = ep5.c(ad4.w(document.thumbs, op7.V1, false, null, false), j.document);
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.A1 = false;
            imageReceiver.d0(c, "120_140", null, null, null, 1);
            imageReceiver.h1 = new h12((Object) resultCallback, h2, (byte) 5);
            dp5.z().I(imageReceiver, null);
        }
    }

    public j04(int i) {
        this.f = new ArrayList();
        this.g = i;
    }

    public j04(int i, TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        this.e = tL_chatThemeUniqueGift.gift.slug;
        this.c = fsb.c(tL_chatThemeUniqueGift);
        this.d = tL_chatThemeUniqueGift;
        i04 i04Var = new i04();
        i04Var.c = tL_chatThemeUniqueGift;
        i04Var.d = 0;
        arrayList.add(i04Var);
        i04 i04Var2 = new i04();
        i04Var2.c = tL_chatThemeUniqueGift;
        i04Var2.d = 1;
        arrayList.add(i04Var2);
    }
}
