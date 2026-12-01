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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class n04 {
    public static final int[] h = {ctb.ra, ctb.rb, ctb.Fi, ctb.Ee, ctb.Fe, ctb.Ge, ctb.He, ctb.Ie};
    public boolean a;
    public boolean b;
    public fub c;
    public TLRPC.ChatTheme d;
    public String e;
    public final ArrayList f;
    public final int g;

    public n04(int i, TLRPC.TL_theme tL_theme) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        String str = tL_theme.emoticon;
        this.e = str;
        this.c = new fub(str, null);
        this.d = TLRPC.ChatTheme.ofEmoticon(str);
        m04 m04Var = new m04();
        m04Var.b = tL_theme;
        m04Var.d = 0;
        arrayList.add(m04Var);
        m04 m04Var2 = new m04();
        m04Var2.b = tL_theme;
        m04Var2.d = 1;
        arrayList.add(m04Var2);
    }

    public static n04 a(int i) {
        n04 n04Var = new n04(i);
        n04Var.e = "❌";
        n04Var.c = fub.d("❌");
        n04Var.d = TLRPC.ChatTheme.ofEmoticon("❌");
        n04Var.b = true;
        m04 m04Var = new m04();
        m04Var.a = d(true);
        ArrayList arrayList = n04Var.f;
        arrayList.add(m04Var);
        m04 m04Var2 = new m04();
        m04Var2.a = d(false);
        arrayList.add(m04Var2);
        return n04Var;
    }

    public static n04 b(int i) {
        n04 n04Var = new n04(i);
        n04Var.e = "🏠";
        n04Var.c = fub.d("🏠");
        n04Var.d = TLRPC.ChatTheme.ofEmoticon(n04Var.e);
        m04 m04Var = new m04();
        m04Var.a = ctb.O0("Blue");
        m04Var.e = 99;
        ArrayList arrayList = n04Var.f;
        arrayList.add(m04Var);
        m04 m04Var2 = new m04();
        m04Var2.a = ctb.O0("Day");
        m04Var2.e = 9;
        arrayList.add(m04Var2);
        m04 m04Var3 = new m04();
        m04Var3.a = ctb.O0("Night");
        m04Var3.e = 0;
        arrayList.add(m04Var3);
        m04 m04Var4 = new m04();
        m04Var4.a = ctb.O0("Dark Blue");
        m04Var4.e = 0;
        arrayList.add(m04Var4);
        return n04Var;
    }

    public static n04 c(int i, TLRPC.TL_theme tL_theme) {
        n04 n04Var = new n04(i);
        String str = tL_theme.emoticon;
        n04Var.e = str;
        n04Var.c = new fub(str, null);
        n04Var.d = TLRPC.ChatTheme.ofEmoticon(str);
        for (int i2 = 0; i2 < tL_theme.settings.size(); i2++) {
            m04 m04Var = new m04();
            m04Var.b = tL_theme;
            m04Var.d = i2;
            n04Var.f.add(m04Var);
        }
        return n04Var;
    }

    public static btb d(boolean z) {
        btb B0 = z ? ctb.J : ctb.B0();
        if (z != B0.o()) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
            B0 = ctb.O0(z ? sharedPreferences.getString("lastDarkTheme", "Dark Blue") : sharedPreferences.getString("lastDayTheme", "Blue"));
            if (B0 == null) {
                B0 = ctb.O0(z ? "Dark Blue" : "Blue");
            }
        }
        return new btb(B0);
    }

    public static int f(SparseIntArray sparseIntArray, int i) {
        if (sparseIntArray == null) {
            return ctb.D0(i);
        }
        try {
            int indexOfKey = sparseIntArray.indexOfKey(i);
            if (indexOfKey >= 0) {
                return sparseIntArray.valueAt(indexOfKey);
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
        return ctb.D0(i);
    }

    public static void o(int i, long j, shc shcVar, TLRPC.WallPaper wallPaper) {
        if (wallPaper.pattern) {
            gl.d3(new kl3(i, b1d.b(wallPaper), !TextUtils.isEmpty(wallPaper.slug), wallPaper, new n72(shcVar, (byte) 1)));
        } else {
            dg2.e(i);
            dg2.s.c(new ht(j, (Object) new cu0(i, j, shcVar, wallPaper), (byte) 9));
        }
    }

    public static void q(btb btbVar, int i) {
        String str;
        String str2;
        SparseArray sparseArray;
        atb atbVar;
        if (btbVar != null) {
            if (i < 0 || (sparseArray = btbVar.b0) == null || !((atbVar = (atb) sparseArray.get(i)) == null || atbVar.z)) {
                if (btbVar.k().equals("Blue") && i == 99) {
                    return;
                }
                if (btbVar.k().equals("Day") && i == 9) {
                    return;
                }
                if (btbVar.k().equals("Night") && i == 0) {
                    return;
                }
                if (btbVar.k().equals("Dark Blue") && i == 0) {
                    return;
                }
                if (btbVar.o()) {
                    str = "lastDarkCustomTheme";
                    str2 = "lastDarkCustomThemeAccentId";
                } else {
                    str = "lastDayCustomTheme";
                    str2 = "lastDayCustomThemeAccentId";
                }
                a.b.getSharedPreferences("themeconfig", 0).edit().putString(str, btbVar.k()).putInt(str2, i).apply();
            }
        }
    }

    public final TLRPC.Document e() {
        TLRPC.ChatTheme chatTheme = this.d;
        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            return eyb.e(((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift);
        }
        if (chatTheme instanceof TLRPC.TL_chatTheme) {
            return ov6.d0(this.g).V(((TLRPC.TL_chatTheme) this.d).emoticon);
        }
        return null;
    }

    public final SparseIntArray g(int i, int i2) {
        atb atbVar;
        SparseIntArray R0;
        int indexOfKey;
        btb btbVar;
        atb atbVar2;
        ArrayList arrayList = this.f;
        SparseIntArray sparseIntArray = ((m04) arrayList.get(i2)).f;
        if (sparseIntArray != null) {
            return sparseIntArray;
        }
        btb i3 = i(i2);
        if (i3 == null) {
            int i4 = ((m04) arrayList.get(i2)).d;
            io5 io5Var = (io5) arrayList.get(i2);
            TLRPC.TL_theme tL_theme = ((m04) arrayList.get(i2)).b;
            btb O0 = io5Var != null ? ctb.O0(ctb.q0(((m04) io5Var).b(i4))) : ctb.O0("Blue");
            if (O0 != null) {
                btb btbVar2 = new btb(O0);
                if (io5Var != null) {
                    m04 m04Var = (m04) io5Var;
                    atbVar2 = btbVar2.c(m04Var.a(), m04Var.b(i4), tL_theme, i, true);
                } else {
                    atbVar2 = null;
                }
                if (atbVar2 != null) {
                    btbVar2.u(atbVar2.a);
                }
                atbVar = atbVar2;
                i3 = btbVar2;
            }
            atbVar = null;
        } else {
            SparseArray sparseArray = i3.b0;
            if (sparseArray != null) {
                atbVar = (atb) sparseArray.get(((m04) arrayList.get(i2)).e);
            }
            atbVar = null;
        }
        if (i3 == null) {
            return sparseIntArray;
        }
        String[] strArr = new String[1];
        if (i3.b != null) {
            R0 = ctb.R0(new File(i3.b), null, strArr);
        } else {
            String str = i3.d;
            R0 = str != null ? ctb.R0(null, str, strArr) : new SparseIntArray();
        }
        int i5 = 0;
        ((m04) arrayList.get(i2)).g = strArr[0];
        if (atbVar != null) {
            SparseIntArray clone = R0.clone();
            atbVar.d(R0, clone);
            fub fubVar = this.c;
            if (fubVar != null && !TextUtils.isEmpty(fubVar.b) && (btbVar = atbVar.b) != null && btbVar.b == null && !btbVar.o()) {
                atb.g(clone);
            }
            R0 = clone;
        }
        SparseIntArray sparseIntArray2 = ctb.im;
        SparseIntArray sparseIntArray3 = new SparseIntArray();
        ((m04) arrayList.get(i2)).f = sparseIntArray3;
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
                ae4.g(e, true);
                return sparseIntArray3;
            }
        }
    }

    public final long h(int i) {
        return ((m04) this.f.get(i)).a();
    }

    public final btb i(int i) {
        return ((m04) this.f.get(i)).a;
    }

    public final TLRPC.WallPaper j(int i) {
        m04 m04Var = (m04) this.f.get(i);
        TLRPC.ThemeSettings b = m04Var.b(m04Var.d);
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
                ((m04) arrayList.get(i2)).h = f(g, ctb.ra);
                ((m04) arrayList.get(i2)).i = f(g, ctb.rb);
                ((m04) arrayList.get(i2)).j = f(g, ctb.Fi);
                ((m04) arrayList.get(i2)).k = g.get(ctb.Ee, 0);
                ((m04) arrayList.get(i2)).l = g.get(ctb.Fe, 0);
                ((m04) arrayList.get(i2)).m = g.get(ctb.Ge, 0);
                ((m04) arrayList.get(i2)).n = g.get(ctb.He, 0);
                m04 m04Var = (m04) arrayList.get(i2);
                g.get(ctb.Ie, 0);
                m04Var.getClass();
                if (((m04) arrayList.get(i2)).a != null && ((m04) arrayList.get(i2)).a.k().equals("Blue")) {
                    if ((((m04) arrayList.get(i2)).e >= 0 ? ((m04) arrayList.get(i2)).e : ((m04) arrayList.get(i2)).a.Z) == 99) {
                        ((m04) arrayList.get(i2)).k = -2368069;
                        ((m04) arrayList.get(i2)).l = -9722489;
                        ((m04) arrayList.get(i2)).m = -2762611;
                        ((m04) arrayList.get(i2)).n = -7817084;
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
            o(this.g, j.id, new l04(resultCallback, h2, (byte) 0), j);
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
        Bitmap bitmap = (Bitmap) dg2.e(this.g).a.get(Long.valueOf(h2));
        if (bitmap == null) {
            bitmap = s8f.b("thumb_" + h2);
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
            jq5 c = jq5.c(vd4.x(document.thumbs, nr7.V1, false, null, false), j.document);
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.A1 = false;
            imageReceiver.d0(c, "120_140", null, null, null, 1);
            imageReceiver.h1 = new u02((Object) resultCallback, h2, (byte) 5);
            iq5.z().I(imageReceiver, null);
        }
    }

    public n04(int i) {
        this.f = new ArrayList();
        this.g = i;
    }

    public n04(int i, TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        this.e = tL_chatThemeUniqueGift.gift.slug;
        this.c = fub.c(tL_chatThemeUniqueGift);
        this.d = tL_chatThemeUniqueGift;
        m04 m04Var = new m04();
        m04Var.c = tL_chatThemeUniqueGift;
        m04Var.d = 0;
        arrayList.add(m04Var);
        m04 m04Var2 = new m04();
        m04Var2.c = tL_chatThemeUniqueGift;
        m04Var2.d = 1;
        arrayList.add(m04Var2);
    }
}
