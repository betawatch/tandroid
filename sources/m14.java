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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class m14 {
    public static final int[] h = {svb.ra, svb.rb, svb.Di, svb.Ee, svb.Fe, svb.Ge, svb.He, svb.Ie};
    public boolean a;
    public boolean b;
    public vwb c;
    public TLRPC.ChatTheme d;
    public String e;
    public final ArrayList f;
    public final int g;

    public m14(int i, TLRPC.TL_theme tL_theme) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        String str = tL_theme.emoticon;
        this.e = str;
        this.c = new vwb(str, null);
        this.d = TLRPC.ChatTheme.ofEmoticon(str);
        l14 l14Var = new l14();
        l14Var.b = tL_theme;
        l14Var.d = 0;
        arrayList.add(l14Var);
        l14 l14Var2 = new l14();
        l14Var2.b = tL_theme;
        l14Var2.d = 1;
        arrayList.add(l14Var2);
    }

    public static m14 a(int i) {
        m14 m14Var = new m14(i);
        m14Var.e = "❌";
        m14Var.c = vwb.d("❌");
        m14Var.d = TLRPC.ChatTheme.ofEmoticon("❌");
        m14Var.b = true;
        l14 l14Var = new l14();
        l14Var.a = d(true);
        ArrayList arrayList = m14Var.f;
        arrayList.add(l14Var);
        l14 l14Var2 = new l14();
        l14Var2.a = d(false);
        arrayList.add(l14Var2);
        return m14Var;
    }

    public static m14 b(int i) {
        m14 m14Var = new m14(i);
        m14Var.e = "🏠";
        m14Var.c = vwb.d("🏠");
        m14Var.d = TLRPC.ChatTheme.ofEmoticon(m14Var.e);
        l14 l14Var = new l14();
        l14Var.a = svb.P0("Blue");
        l14Var.e = 99;
        ArrayList arrayList = m14Var.f;
        arrayList.add(l14Var);
        l14 l14Var2 = new l14();
        l14Var2.a = svb.P0("Day");
        l14Var2.e = 9;
        arrayList.add(l14Var2);
        l14 l14Var3 = new l14();
        l14Var3.a = svb.P0("Night");
        l14Var3.e = 0;
        arrayList.add(l14Var3);
        l14 l14Var4 = new l14();
        l14Var4.a = svb.P0("Dark Blue");
        l14Var4.e = 0;
        arrayList.add(l14Var4);
        return m14Var;
    }

    public static m14 c(int i, TLRPC.TL_theme tL_theme) {
        m14 m14Var = new m14(i);
        String str = tL_theme.emoticon;
        m14Var.e = str;
        m14Var.c = new vwb(str, null);
        m14Var.d = TLRPC.ChatTheme.ofEmoticon(str);
        for (int i2 = 0; i2 < tL_theme.settings.size(); i2++) {
            l14 l14Var = new l14();
            l14Var.b = tL_theme;
            l14Var.d = i2;
            m14Var.f.add(l14Var);
        }
        return m14Var;
    }

    public static rvb d(boolean z) {
        rvb C0 = z ? svb.J : svb.C0();
        if (z != C0.o()) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
            C0 = svb.P0(z ? sharedPreferences.getString("lastDarkTheme", "Dark Blue") : sharedPreferences.getString("lastDayTheme", "Blue"));
            if (C0 == null) {
                C0 = svb.P0(z ? "Dark Blue" : "Blue");
            }
        }
        return new rvb(C0);
    }

    public static int f(SparseIntArray sparseIntArray, int i) {
        if (sparseIntArray == null) {
            return svb.E0(i);
        }
        try {
            int indexOfKey = sparseIntArray.indexOfKey(i);
            if (indexOfKey >= 0) {
                return sparseIntArray.valueAt(indexOfKey);
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
        return svb.E0(i);
    }

    public static void o(int i, long j, mkc mkcVar, TLRPC.WallPaper wallPaper) {
        if (wallPaper.pattern) {
            ul.e3(new jm3(i, v3d.b(wallPaper), !TextUtils.isEmpty(wallPaper.slug), wallPaper, new f82(mkcVar, (byte) 1)));
        } else {
            vg2.e(i);
            vg2.s.b(new bu(j, (Object) new uu0(i, j, mkcVar, wallPaper), (byte) 9));
        }
    }

    public static void q(rvb rvbVar, int i) {
        String str;
        String str2;
        SparseArray sparseArray;
        qvb qvbVar;
        if (rvbVar != null) {
            if (i < 0 || (sparseArray = rvbVar.b0) == null || !((qvbVar = (qvb) sparseArray.get(i)) == null || qvbVar.z)) {
                if (rvbVar.k().equals("Blue") && i == 99) {
                    return;
                }
                if (rvbVar.k().equals("Day") && i == 9) {
                    return;
                }
                if (rvbVar.k().equals("Night") && i == 0) {
                    return;
                }
                if (rvbVar.k().equals("Dark Blue") && i == 0) {
                    return;
                }
                if (rvbVar.o()) {
                    str = "lastDarkCustomTheme";
                    str2 = "lastDarkCustomThemeAccentId";
                } else {
                    str = "lastDayCustomTheme";
                    str2 = "lastDayCustomThemeAccentId";
                }
                a.b.getSharedPreferences("themeconfig", 0).edit().putString(str, rvbVar.k()).putInt(str2, i).apply();
            }
        }
    }

    public final TLRPC.Document e() {
        TLRPC.ChatTheme chatTheme = this.d;
        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            return u0c.e(((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift);
        }
        if (chatTheme instanceof TLRPC.TL_chatTheme) {
            return yw6.d0(this.g).V(((TLRPC.TL_chatTheme) this.d).emoticon);
        }
        return null;
    }

    public final SparseIntArray g(int i, int i2) {
        qvb qvbVar;
        SparseIntArray S0;
        int indexOfKey;
        rvb rvbVar;
        qvb qvbVar2;
        ArrayList arrayList = this.f;
        SparseIntArray sparseIntArray = ((l14) arrayList.get(i2)).f;
        if (sparseIntArray != null) {
            return sparseIntArray;
        }
        rvb i3 = i(i2);
        if (i3 == null) {
            int i4 = ((l14) arrayList.get(i2)).d;
            qp5 qp5Var = (qp5) arrayList.get(i2);
            TLRPC.TL_theme tL_theme = ((l14) arrayList.get(i2)).b;
            rvb P0 = qp5Var != null ? svb.P0(svb.q0(((l14) qp5Var).b(i4))) : svb.P0("Blue");
            if (P0 != null) {
                rvb rvbVar2 = new rvb(P0);
                if (qp5Var != null) {
                    l14 l14Var = (l14) qp5Var;
                    qvbVar2 = rvbVar2.c(l14Var.a(), l14Var.b(i4), tL_theme, i, true);
                } else {
                    qvbVar2 = null;
                }
                if (qvbVar2 != null) {
                    rvbVar2.u(qvbVar2.a);
                }
                qvbVar = qvbVar2;
                i3 = rvbVar2;
            }
            qvbVar = null;
        } else {
            SparseArray sparseArray = i3.b0;
            if (sparseArray != null) {
                qvbVar = (qvb) sparseArray.get(((l14) arrayList.get(i2)).e);
            }
            qvbVar = null;
        }
        if (i3 == null) {
            return sparseIntArray;
        }
        String[] strArr = new String[1];
        if (i3.b != null) {
            S0 = svb.S0(new File(i3.b), null, strArr);
        } else {
            String str = i3.d;
            S0 = str != null ? svb.S0(null, str, strArr) : new SparseIntArray();
        }
        int i5 = 0;
        ((l14) arrayList.get(i2)).g = strArr[0];
        if (qvbVar != null) {
            SparseIntArray clone = S0.clone();
            qvbVar.d(S0, clone);
            vwb vwbVar = this.c;
            if (vwbVar != null && !TextUtils.isEmpty(vwbVar.b) && (rvbVar = qvbVar.b) != null && rvbVar.b == null && !rvbVar.o()) {
                qvb.g(clone);
            }
            S0 = clone;
        }
        SparseIntArray sparseIntArray2 = svb.gm;
        SparseIntArray sparseIntArray3 = new SparseIntArray();
        ((l14) arrayList.get(i2)).f = sparseIntArray3;
        while (true) {
            try {
                int[] iArr = h;
                if (i5 >= iArr.length) {
                    return sparseIntArray3;
                }
                int i6 = iArr[i5];
                int indexOfKey2 = S0.indexOfKey(i6);
                if (indexOfKey2 >= 0) {
                    sparseIntArray3.put(i6, S0.valueAt(indexOfKey2));
                } else {
                    int i7 = sparseIntArray2.get(i6, -1);
                    if (i7 >= 0 && (indexOfKey = S0.indexOfKey(i7)) >= 0) {
                        sparseIntArray3.put(i6, S0.valueAt(indexOfKey));
                    }
                }
                i5++;
            } catch (Exception e) {
                if4.g(e, true);
                return sparseIntArray3;
            }
        }
    }

    public final long h(int i) {
        return ((l14) this.f.get(i)).a();
    }

    public final rvb i(int i) {
        return ((l14) this.f.get(i)).a;
    }

    public final TLRPC.WallPaper j(int i) {
        l14 l14Var = (l14) this.f.get(i);
        TLRPC.ThemeSettings b = l14Var.b(l14Var.d);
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
                ((l14) arrayList.get(i2)).h = f(g, svb.ra);
                ((l14) arrayList.get(i2)).i = f(g, svb.rb);
                ((l14) arrayList.get(i2)).j = f(g, svb.Di);
                ((l14) arrayList.get(i2)).k = g.get(svb.Ee, 0);
                ((l14) arrayList.get(i2)).l = g.get(svb.Fe, 0);
                ((l14) arrayList.get(i2)).m = g.get(svb.Ge, 0);
                ((l14) arrayList.get(i2)).n = g.get(svb.He, 0);
                l14 l14Var = (l14) arrayList.get(i2);
                g.get(svb.Ie, 0);
                l14Var.getClass();
                if (((l14) arrayList.get(i2)).a != null && ((l14) arrayList.get(i2)).a.k().equals("Blue")) {
                    if ((((l14) arrayList.get(i2)).e >= 0 ? ((l14) arrayList.get(i2)).e : ((l14) arrayList.get(i2)).a.Z) == 99) {
                        ((l14) arrayList.get(i2)).k = -2368069;
                        ((l14) arrayList.get(i2)).l = -9722489;
                        ((l14) arrayList.get(i2)).m = -2762611;
                        ((l14) arrayList.get(i2)).n = -7817084;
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
            o(this.g, j.id, new k14(resultCallback, h2, (byte) 0), j);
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
        Bitmap bitmap = (Bitmap) vg2.e(this.g).a.get(Long.valueOf(h2));
        if (bitmap == null) {
            bitmap = qbf.b("thumb_" + h2);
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
            sr5 c = sr5.c(df4.x(document.thumbs, yt7.V1, false, null, false), j.document);
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.A1 = false;
            imageReceiver.d0(c, "120_140", null, null, null, 1);
            imageReceiver.h1 = new m12((Object) resultCallback, h2, (byte) 5);
            rr5.z().J(imageReceiver, null);
        }
    }

    public m14(int i) {
        this.f = new ArrayList();
        this.g = i;
    }

    public m14(int i, TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        this.e = tL_chatThemeUniqueGift.gift.slug;
        this.c = vwb.c(tL_chatThemeUniqueGift);
        this.d = tL_chatThemeUniqueGift;
        l14 l14Var = new l14();
        l14Var.c = tL_chatThemeUniqueGift;
        l14Var.d = 0;
        arrayList.add(l14Var);
        l14 l14Var2 = new l14();
        l14Var2.c = tL_chatThemeUniqueGift;
        l14Var2.d = 1;
        arrayList.add(l14Var2);
    }
}
