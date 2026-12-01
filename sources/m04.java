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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class m04 {
    public static final int[] h = {etb.ra, etb.rb, etb.Fi, etb.Ee, etb.Fe, etb.Ge, etb.He, etb.Ie};
    public boolean a;
    public boolean b;
    public hub c;
    public TLRPC.ChatTheme d;
    public String e;
    public final ArrayList f;
    public final int g;

    public m04(int i, TLRPC.TL_theme tL_theme) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        String str = tL_theme.emoticon;
        this.e = str;
        this.c = new hub(str, null);
        this.d = TLRPC.ChatTheme.ofEmoticon(str);
        l04 l04Var = new l04();
        l04Var.b = tL_theme;
        l04Var.d = 0;
        arrayList.add(l04Var);
        l04 l04Var2 = new l04();
        l04Var2.b = tL_theme;
        l04Var2.d = 1;
        arrayList.add(l04Var2);
    }

    public static m04 a(int i) {
        m04 m04Var = new m04(i);
        m04Var.e = "❌";
        m04Var.c = hub.d("❌");
        m04Var.d = TLRPC.ChatTheme.ofEmoticon("❌");
        m04Var.b = true;
        l04 l04Var = new l04();
        l04Var.a = d(true);
        ArrayList arrayList = m04Var.f;
        arrayList.add(l04Var);
        l04 l04Var2 = new l04();
        l04Var2.a = d(false);
        arrayList.add(l04Var2);
        return m04Var;
    }

    public static m04 b(int i) {
        m04 m04Var = new m04(i);
        m04Var.e = "🏠";
        m04Var.c = hub.d("🏠");
        m04Var.d = TLRPC.ChatTheme.ofEmoticon(m04Var.e);
        l04 l04Var = new l04();
        l04Var.a = etb.O0("Blue");
        l04Var.e = 99;
        ArrayList arrayList = m04Var.f;
        arrayList.add(l04Var);
        l04 l04Var2 = new l04();
        l04Var2.a = etb.O0("Day");
        l04Var2.e = 9;
        arrayList.add(l04Var2);
        l04 l04Var3 = new l04();
        l04Var3.a = etb.O0("Night");
        l04Var3.e = 0;
        arrayList.add(l04Var3);
        l04 l04Var4 = new l04();
        l04Var4.a = etb.O0("Dark Blue");
        l04Var4.e = 0;
        arrayList.add(l04Var4);
        return m04Var;
    }

    public static m04 c(int i, TLRPC.TL_theme tL_theme) {
        m04 m04Var = new m04(i);
        String str = tL_theme.emoticon;
        m04Var.e = str;
        m04Var.c = new hub(str, null);
        m04Var.d = TLRPC.ChatTheme.ofEmoticon(str);
        for (int i2 = 0; i2 < tL_theme.settings.size(); i2++) {
            l04 l04Var = new l04();
            l04Var.b = tL_theme;
            l04Var.d = i2;
            m04Var.f.add(l04Var);
        }
        return m04Var;
    }

    public static dtb d(boolean z) {
        dtb B0 = z ? etb.J : etb.B0();
        if (z != B0.o()) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
            B0 = etb.O0(z ? sharedPreferences.getString("lastDarkTheme", "Dark Blue") : sharedPreferences.getString("lastDayTheme", "Blue"));
            if (B0 == null) {
                B0 = etb.O0(z ? "Dark Blue" : "Blue");
            }
        }
        return new dtb(B0);
    }

    public static int f(SparseIntArray sparseIntArray, int i) {
        if (sparseIntArray == null) {
            return etb.D0(i);
        }
        try {
            int indexOfKey = sparseIntArray.indexOfKey(i);
            if (indexOfKey >= 0) {
                return sparseIntArray.valueAt(indexOfKey);
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
        return etb.D0(i);
    }

    public static void o(int i, long j, vhc vhcVar, TLRPC.WallPaper wallPaper) {
        if (wallPaper.pattern) {
            gl.d3(new kl3(i, c1d.b(wallPaper), !TextUtils.isEmpty(wallPaper.slug), wallPaper, new n72(vhcVar, (byte) 1)));
        } else {
            dg2.e(i);
            dg2.s.c(new ht(j, (Object) new cu0(i, j, vhcVar, wallPaper), (byte) 9));
        }
    }

    public static void q(dtb dtbVar, int i) {
        String str;
        String str2;
        SparseArray sparseArray;
        ctb ctbVar;
        if (dtbVar != null) {
            if (i < 0 || (sparseArray = dtbVar.b0) == null || !((ctbVar = (ctb) sparseArray.get(i)) == null || ctbVar.z)) {
                if (dtbVar.k().equals("Blue") && i == 99) {
                    return;
                }
                if (dtbVar.k().equals("Day") && i == 9) {
                    return;
                }
                if (dtbVar.k().equals("Night") && i == 0) {
                    return;
                }
                if (dtbVar.k().equals("Dark Blue") && i == 0) {
                    return;
                }
                if (dtbVar.o()) {
                    str = "lastDarkCustomTheme";
                    str2 = "lastDarkCustomThemeAccentId";
                } else {
                    str = "lastDayCustomTheme";
                    str2 = "lastDayCustomThemeAccentId";
                }
                a.b.getSharedPreferences("themeconfig", 0).edit().putString(str, dtbVar.k()).putInt(str2, i).apply();
            }
        }
    }

    public final TLRPC.Document e() {
        TLRPC.ChatTheme chatTheme = this.d;
        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            return gyb.e(((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift);
        }
        if (chatTheme instanceof TLRPC.TL_chatTheme) {
            return nv6.d0(this.g).V(((TLRPC.TL_chatTheme) this.d).emoticon);
        }
        return null;
    }

    public final SparseIntArray g(int i, int i2) {
        ctb ctbVar;
        SparseIntArray R0;
        int indexOfKey;
        dtb dtbVar;
        ctb ctbVar2;
        ArrayList arrayList = this.f;
        SparseIntArray sparseIntArray = ((l04) arrayList.get(i2)).f;
        if (sparseIntArray != null) {
            return sparseIntArray;
        }
        dtb i3 = i(i2);
        if (i3 == null) {
            int i4 = ((l04) arrayList.get(i2)).d;
            ho5 ho5Var = (ho5) arrayList.get(i2);
            TLRPC.TL_theme tL_theme = ((l04) arrayList.get(i2)).b;
            dtb O0 = ho5Var != null ? etb.O0(etb.q0(((l04) ho5Var).b(i4))) : etb.O0("Blue");
            if (O0 != null) {
                dtb dtbVar2 = new dtb(O0);
                if (ho5Var != null) {
                    l04 l04Var = (l04) ho5Var;
                    ctbVar2 = dtbVar2.c(l04Var.a(), l04Var.b(i4), tL_theme, i, true);
                } else {
                    ctbVar2 = null;
                }
                if (ctbVar2 != null) {
                    dtbVar2.u(ctbVar2.a);
                }
                ctbVar = ctbVar2;
                i3 = dtbVar2;
            }
            ctbVar = null;
        } else {
            SparseArray sparseArray = i3.b0;
            if (sparseArray != null) {
                ctbVar = (ctb) sparseArray.get(((l04) arrayList.get(i2)).e);
            }
            ctbVar = null;
        }
        if (i3 == null) {
            return sparseIntArray;
        }
        String[] strArr = new String[1];
        if (i3.b != null) {
            R0 = etb.R0(new File(i3.b), null, strArr);
        } else {
            String str = i3.d;
            R0 = str != null ? etb.R0(null, str, strArr) : new SparseIntArray();
        }
        int i5 = 0;
        ((l04) arrayList.get(i2)).g = strArr[0];
        if (ctbVar != null) {
            SparseIntArray clone = R0.clone();
            ctbVar.d(R0, clone);
            hub hubVar = this.c;
            if (hubVar != null && !TextUtils.isEmpty(hubVar.b) && (dtbVar = ctbVar.b) != null && dtbVar.b == null && !dtbVar.o()) {
                ctb.g(clone);
            }
            R0 = clone;
        }
        SparseIntArray sparseIntArray2 = etb.im;
        SparseIntArray sparseIntArray3 = new SparseIntArray();
        ((l04) arrayList.get(i2)).f = sparseIntArray3;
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
                zd4.g(e, true);
                return sparseIntArray3;
            }
        }
    }

    public final long h(int i) {
        return ((l04) this.f.get(i)).a();
    }

    public final dtb i(int i) {
        return ((l04) this.f.get(i)).a;
    }

    public final TLRPC.WallPaper j(int i) {
        l04 l04Var = (l04) this.f.get(i);
        TLRPC.ThemeSettings b = l04Var.b(l04Var.d);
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
                ((l04) arrayList.get(i2)).h = f(g, etb.ra);
                ((l04) arrayList.get(i2)).i = f(g, etb.rb);
                ((l04) arrayList.get(i2)).j = f(g, etb.Fi);
                ((l04) arrayList.get(i2)).k = g.get(etb.Ee, 0);
                ((l04) arrayList.get(i2)).l = g.get(etb.Fe, 0);
                ((l04) arrayList.get(i2)).m = g.get(etb.Ge, 0);
                ((l04) arrayList.get(i2)).n = g.get(etb.He, 0);
                l04 l04Var = (l04) arrayList.get(i2);
                g.get(etb.Ie, 0);
                l04Var.getClass();
                if (((l04) arrayList.get(i2)).a != null && ((l04) arrayList.get(i2)).a.k().equals("Blue")) {
                    if ((((l04) arrayList.get(i2)).e >= 0 ? ((l04) arrayList.get(i2)).e : ((l04) arrayList.get(i2)).a.Z) == 99) {
                        ((l04) arrayList.get(i2)).k = -2368069;
                        ((l04) arrayList.get(i2)).l = -9722489;
                        ((l04) arrayList.get(i2)).m = -2762611;
                        ((l04) arrayList.get(i2)).n = -7817084;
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
            o(this.g, j.id, new k04(resultCallback, h2, (byte) 0), j);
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
            bitmap = t8f.b("thumb_" + h2);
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
            iq5 c = iq5.c(ud4.x(document.thumbs, or7.V1, false, null, false), j.document);
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.A1 = false;
            imageReceiver.d0(c, "120_140", null, null, null, 1);
            imageReceiver.h1 = new u02((Object) resultCallback, h2, (byte) 5);
            hq5.z().I(imageReceiver, null);
        }
    }

    public m04(int i) {
        this.f = new ArrayList();
        this.g = i;
    }

    public m04(int i, TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        this.e = tL_chatThemeUniqueGift.gift.slug;
        this.c = hub.c(tL_chatThemeUniqueGift);
        this.d = tL_chatThemeUniqueGift;
        l04 l04Var = new l04();
        l04Var.c = tL_chatThemeUniqueGift;
        l04Var.d = 0;
        arrayList.add(l04Var);
        l04 l04Var2 = new l04();
        l04Var2.c = tL_chatThemeUniqueGift;
        l04Var2.d = 1;
        arrayList.add(l04Var2);
    }
}
