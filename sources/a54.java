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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class a54 {
    public static final int[] h = {j6c.la, j6c.lb, j6c.xi, j6c.ye, j6c.ze, j6c.Ae, j6c.Be, j6c.Ce};
    public boolean a;
    public boolean b;
    public r7c c;
    public TLRPC.ChatTheme d;
    public String e;
    public final ArrayList f;
    public final int g;

    public a54(int i, TLRPC.TL_theme tL_theme) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        String str = tL_theme.emoticon;
        this.e = str;
        this.c = new r7c(str, null);
        this.d = TLRPC.ChatTheme.ofEmoticon(str);
        z44 z44Var = new z44();
        z44Var.b = tL_theme;
        z44Var.d = 0;
        arrayList.add(z44Var);
        z44 z44Var2 = new z44();
        z44Var2.b = tL_theme;
        z44Var2.d = 1;
        arrayList.add(z44Var2);
    }

    public static a54 a(int i) {
        a54 a54Var = new a54(i);
        a54Var.e = "❌";
        a54Var.c = r7c.d("❌");
        a54Var.d = TLRPC.ChatTheme.ofEmoticon("❌");
        a54Var.b = true;
        z44 z44Var = new z44();
        z44Var.a = d(true);
        ArrayList arrayList = a54Var.f;
        arrayList.add(z44Var);
        z44 z44Var2 = new z44();
        z44Var2.a = d(false);
        arrayList.add(z44Var2);
        return a54Var;
    }

    public static a54 b(int i) {
        a54 a54Var = new a54(i);
        a54Var.e = "🏠";
        a54Var.c = r7c.d("🏠");
        a54Var.d = TLRPC.ChatTheme.ofEmoticon(a54Var.e);
        z44 z44Var = new z44();
        z44Var.a = j6c.O0("Blue");
        z44Var.e = 99;
        ArrayList arrayList = a54Var.f;
        arrayList.add(z44Var);
        z44 z44Var2 = new z44();
        z44Var2.a = j6c.O0("Day");
        z44Var2.e = 9;
        arrayList.add(z44Var2);
        z44 z44Var3 = new z44();
        z44Var3.a = j6c.O0("Night");
        z44Var3.e = 0;
        arrayList.add(z44Var3);
        z44 z44Var4 = new z44();
        z44Var4.a = j6c.O0("Dark Blue");
        z44Var4.e = 0;
        arrayList.add(z44Var4);
        return a54Var;
    }

    public static a54 c(int i, TLRPC.TL_theme tL_theme) {
        a54 a54Var = new a54(i);
        String str = tL_theme.emoticon;
        a54Var.e = str;
        a54Var.c = new r7c(str, null);
        a54Var.d = TLRPC.ChatTheme.ofEmoticon(str);
        for (int i2 = 0; i2 < tL_theme.settings.size(); i2++) {
            z44 z44Var = new z44();
            z44Var.b = tL_theme;
            z44Var.d = i2;
            a54Var.f.add(z44Var);
        }
        return a54Var;
    }

    public static i6c d(boolean z) {
        i6c A0 = z ? j6c.J : j6c.A0();
        if (z != A0.o()) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
            A0 = j6c.O0(z ? sharedPreferences.getString("lastDarkTheme", "Dark Blue") : sharedPreferences.getString("lastDayTheme", "Blue"));
            if (A0 == null) {
                A0 = j6c.O0(z ? "Dark Blue" : "Blue");
            }
        }
        return new i6c(A0);
    }

    public static int f(SparseIntArray sparseIntArray, int i) {
        if (sparseIntArray == null) {
            return j6c.C0(i);
        }
        try {
            int indexOfKey = sparseIntArray.indexOfKey(i);
            if (indexOfKey >= 0) {
                return sparseIntArray.valueAt(indexOfKey);
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
        return j6c.C0(i);
    }

    public static void o(int i, long j, yvc yvcVar, TLRPC.WallPaper wallPaper) {
        if (wallPaper.pattern) {
            cm.f3(new np3(i, vgd.b(wallPaper), !TextUtils.isEmpty(wallPaper.slug), wallPaper, new j92(yvcVar, (byte) 1)));
        } else {
            ki2.e(i);
            ki2.s.b(new ju(j, (Object) new nv0(i, j, yvcVar, wallPaper), (byte) 9));
        }
    }

    public static void q(i6c i6cVar, int i) {
        String str;
        String str2;
        SparseArray sparseArray;
        h6c h6cVar;
        if (i6cVar != null) {
            if (i < 0 || (sparseArray = i6cVar.e0) == null || !((h6cVar = (h6c) sparseArray.get(i)) == null || h6cVar.z)) {
                if (i6cVar.k().equals("Blue") && i == 99) {
                    return;
                }
                if (i6cVar.k().equals("Day") && i == 9) {
                    return;
                }
                if (i6cVar.k().equals("Night") && i == 0) {
                    return;
                }
                if (i6cVar.k().equals("Dark Blue") && i == 0) {
                    return;
                }
                if (i6cVar.o()) {
                    str = "lastDarkCustomTheme";
                    str2 = "lastDarkCustomThemeAccentId";
                } else {
                    str = "lastDayCustomTheme";
                    str2 = "lastDayCustomThemeAccentId";
                }
                a.b.getSharedPreferences("themeconfig", 0).edit().putString(str, i6cVar.k()).putInt(str2, i).apply();
            }
        }
    }

    public final TLRPC.Document e() {
        TLRPC.ChatTheme chatTheme = this.d;
        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            return vbc.e(((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift);
        }
        if (chatTheme instanceof TLRPC.TL_chatTheme) {
            return l47.d0(this.g).V(((TLRPC.TL_chatTheme) this.d).emoticon);
        }
        return null;
    }

    public final SparseIntArray g(int i, int i2) {
        h6c h6cVar;
        SparseIntArray R0;
        int indexOfKey;
        i6c i6cVar;
        h6c h6cVar2;
        ArrayList arrayList = this.f;
        SparseIntArray sparseIntArray = ((z44) arrayList.get(i2)).f;
        if (sparseIntArray != null) {
            return sparseIntArray;
        }
        i6c i3 = i(i2);
        if (i3 == null) {
            int i4 = ((z44) arrayList.get(i2)).d;
            lw5 lw5Var = (lw5) arrayList.get(i2);
            TLRPC.TL_theme tL_theme = ((z44) arrayList.get(i2)).b;
            i6c O0 = lw5Var != null ? j6c.O0(j6c.o0(((z44) lw5Var).b(i4))) : j6c.O0("Blue");
            if (O0 != null) {
                i6c i6cVar2 = new i6c(O0);
                if (lw5Var != null) {
                    z44 z44Var = (z44) lw5Var;
                    h6cVar2 = i6cVar2.c(z44Var.a(), z44Var.b(i4), tL_theme, i, true);
                } else {
                    h6cVar2 = null;
                }
                if (h6cVar2 != null) {
                    i6cVar2.u(h6cVar2.a);
                }
                h6cVar = h6cVar2;
                i3 = i6cVar2;
            }
            h6cVar = null;
        } else {
            SparseArray sparseArray = i3.e0;
            if (sparseArray != null) {
                h6cVar = (h6c) sparseArray.get(((z44) arrayList.get(i2)).e);
            }
            h6cVar = null;
        }
        if (i3 == null) {
            return sparseIntArray;
        }
        String[] strArr = new String[1];
        if (i3.b != null) {
            R0 = j6c.R0(new File(i3.b), null, strArr);
        } else {
            String str = i3.d;
            R0 = str != null ? j6c.R0(null, str, strArr) : new SparseIntArray();
        }
        int i5 = 0;
        ((z44) arrayList.get(i2)).g = strArr[0];
        if (h6cVar != null) {
            SparseIntArray clone = R0.clone();
            h6cVar.d(R0, clone);
            r7c r7cVar = this.c;
            if (r7cVar != null && !TextUtils.isEmpty(r7cVar.b) && (i6cVar = h6cVar.b) != null && i6cVar.b == null && !i6cVar.o()) {
                h6c.g(clone);
            }
            R0 = clone;
        }
        SparseIntArray sparseIntArray2 = j6c.am;
        SparseIntArray sparseIntArray3 = new SparseIntArray();
        ((z44) arrayList.get(i2)).f = sparseIntArray3;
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
                pj4.g(e, true);
                return sparseIntArray3;
            }
        }
    }

    public final long h(int i) {
        return ((z44) this.f.get(i)).a();
    }

    public final i6c i(int i) {
        return ((z44) this.f.get(i)).a;
    }

    public final TLRPC.WallPaper j(int i) {
        z44 z44Var = (z44) this.f.get(i);
        TLRPC.ThemeSettings b = z44Var.b(z44Var.d);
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
                ((z44) arrayList.get(i2)).h = f(g, j6c.la);
                ((z44) arrayList.get(i2)).i = f(g, j6c.lb);
                ((z44) arrayList.get(i2)).j = f(g, j6c.xi);
                ((z44) arrayList.get(i2)).k = g.get(j6c.ye, 0);
                ((z44) arrayList.get(i2)).l = g.get(j6c.ze, 0);
                ((z44) arrayList.get(i2)).m = g.get(j6c.Ae, 0);
                ((z44) arrayList.get(i2)).n = g.get(j6c.Be, 0);
                z44 z44Var = (z44) arrayList.get(i2);
                g.get(j6c.Ce, 0);
                z44Var.getClass();
                if (((z44) arrayList.get(i2)).a != null && ((z44) arrayList.get(i2)).a.k().equals("Blue")) {
                    if ((((z44) arrayList.get(i2)).e >= 0 ? ((z44) arrayList.get(i2)).e : ((z44) arrayList.get(i2)).a.c0) == 99) {
                        ((z44) arrayList.get(i2)).k = -2368069;
                        ((z44) arrayList.get(i2)).l = -9722489;
                        ((z44) arrayList.get(i2)).m = -2762611;
                        ((z44) arrayList.get(i2)).n = -7817084;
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
            o(this.g, j.id, new y44(resultCallback, h2, (byte) 0), j);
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
        Bitmap bitmap = (Bitmap) ki2.e(this.g).a.get(Long.valueOf(h2));
        if (bitmap == null) {
            bitmap = fpf.b("thumb_" + h2);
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
            qy5 c = qy5.c(kj4.x(document.thumbs, v18.V1, false, null, false), j.document);
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.C1 = false;
            imageReceiver.c0(c, "120_140", null, null, null, 1);
            imageReceiver.k1 = new o22((Object) resultCallback, h2, (byte) 5);
            py5.z().J(imageReceiver, null);
        }
    }

    public a54(int i) {
        this.f = new ArrayList();
        this.g = i;
    }

    public a54(int i, TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        this.e = tL_chatThemeUniqueGift.gift.slug;
        this.c = r7c.c(tL_chatThemeUniqueGift);
        this.d = tL_chatThemeUniqueGift;
        z44 z44Var = new z44();
        z44Var.c = tL_chatThemeUniqueGift;
        z44Var.d = 0;
        arrayList.add(z44Var);
        z44 z44Var2 = new z44();
        z44Var2.c = tL_chatThemeUniqueGift;
        z44Var2.d = 1;
        arrayList.add(z44Var2);
    }
}
