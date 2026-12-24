// default package

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class be6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ int c;

    public /* synthetic */ be6(int i, TLObject tLObject) {
        this.a = (byte) 2;
        this.c = i;
        this.b = tLObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01f4 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        String p0;
        k8c k8cVar;
        TLRPC.WallPaperSettings wallPaperSettings;
        switch (this.a) {
            case 0:
                TLObject tLObject = this.b;
                int i = this.c;
                String str = LaunchActivity.J1;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    x57.e0(i).I0(false, true, null);
                    break;
                }
                break;
            case 1:
                TLObject tLObject2 = this.b;
                int i2 = this.c;
                String str2 = LaunchActivity.J1;
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    x57.e0(i2).I0(false, true, null);
                    break;
                }
                break;
            default:
                int i3 = this.c;
                TLObject tLObject3 = this.b;
                l8c.C[i3] = false;
                if (tLObject3 instanceof TL_account.TL_themes) {
                    TL_account.TL_themes tL_themes = (TL_account.TL_themes) tLObject3;
                    l8c.E[i3] = tL_themes.hash;
                    l8c.D[i3] = (int) (System.currentTimeMillis() / 1000);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    int size = l8c.F.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        k8c k8cVar2 = (k8c) l8c.F.get(i4);
                        if (k8cVar2.J != null && k8cVar2.I == i3) {
                            arrayList2.add(k8cVar2);
                        } else if (k8cVar2.f0 != null) {
                            for (int i5 = 0; i5 < k8cVar2.f0.size(); i5++) {
                                j8c j8cVar = (j8c) k8cVar2.f0.get(i5);
                                if (j8cVar.r != null && j8cVar.t == i3) {
                                    arrayList2.add(j8cVar);
                                }
                            }
                        }
                    }
                    int size2 = tL_themes.themes.size();
                    boolean z2 = false;
                    for (int i6 = 0; i6 < size2; i6++) {
                        TLRPC.TL_theme tL_theme = tL_themes.themes.get(i6);
                        if (tL_theme != null) {
                            if (tL_theme.isDefault) {
                                arrayList.add(tL_theme);
                            }
                            ArrayList<TLRPC.ThemeSettings> arrayList3 = tL_theme.settings;
                            if (arrayList3 == null || arrayList3.size() <= 0) {
                                String str3 = "remote" + tL_theme.id;
                                HashMap hashMap = l8c.H;
                                k8c k8cVar3 = (k8c) hashMap.get(str3);
                                if (k8cVar3 == null) {
                                    k8cVar3 = new k8c();
                                    k8cVar3.I = i3;
                                    k8cVar3.b = new File(a.h(), str3.concat(".attheme")).getAbsolutePath();
                                    l8c.F.add(k8cVar3);
                                    l8c.G.add(k8cVar3);
                                    z2 = true;
                                } else {
                                    arrayList2.remove(k8cVar3);
                                }
                                k8cVar3.a = tL_theme.title;
                                k8cVar3.J = tL_theme;
                                hashMap.put(k8cVar3.k(), k8cVar3);
                            } else {
                                for (int i7 = 0; i7 < tL_theme.settings.size(); i7++) {
                                    TLRPC.ThemeSettings themeSettings = tL_theme.settings.get(i7);
                                    if (themeSettings != null && (p0 = l8c.p0(themeSettings)) != null && (k8cVar = (k8c) l8c.H.get(p0)) != null && k8cVar.f0 != null) {
                                        j8c j8cVar2 = (j8c) k8cVar.g0.get(tL_theme.id);
                                        if (j8cVar2 != null) {
                                            if (!k8c.a(j8cVar2, themeSettings)) {
                                                k8c.g(j8cVar2, themeSettings);
                                                k8c k8cVar4 = l8c.I;
                                                if (k8cVar4 == k8cVar && k8cVar4.c0 == j8cVar2.a) {
                                                    l8c.s1(false, false);
                                                    k8c k8cVar5 = l8c.I;
                                                    l8c.K1(k8cVar5, l8c.J == k8cVar5, -1, null);
                                                }
                                                z2 = true;
                                            }
                                            TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                                            j8cVar2.q = (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null || !wallPaperSettings.motion) ? false : true;
                                            arrayList2.remove(j8cVar2);
                                        } else {
                                            j8cVar2 = k8cVar.d(tL_theme, i3, i7);
                                            TextUtils.isEmpty(j8cVar2.o);
                                        }
                                        j8cVar2.z = tL_theme.isDefault;
                                    }
                                }
                            }
                        }
                    }
                    int size3 = arrayList2.size();
                    for (int i8 = 0; i8 < size3; i8++) {
                        Object obj = arrayList2.get(i8);
                        if (obj instanceof k8c) {
                            k8c k8cVar6 = (k8c) obj;
                            k8cVar6.s();
                            l8c.G.remove(k8cVar6);
                            HashMap hashMap2 = l8c.H;
                            hashMap2.remove(k8cVar6.a);
                            g8c g8cVar = k8cVar6.m0;
                            if (g8cVar != null) {
                                g8cVar.a();
                            }
                            l8c.F.remove(k8cVar6);
                            new File(k8cVar6.b).delete();
                            if (l8c.K == k8cVar6) {
                                l8c.K = l8c.L;
                            } else if (l8c.J == k8cVar6) {
                                l8c.J = (k8c) hashMap2.get("Dark Blue");
                                z = true;
                                if (l8c.I == k8cVar6) {
                                    l8c.q(z ? l8c.J : l8c.K, true, z);
                                }
                            }
                            z = false;
                            if (l8c.I == k8cVar6) {
                            }
                        } else if (obj instanceof j8c) {
                            j8c j8cVar3 = (j8c) obj;
                            if (l8c.i0(j8cVar3.b, j8cVar3, false) && l8c.I == j8cVar3.b) {
                                l8c.s1(false, false);
                                k8c k8cVar7 = l8c.I;
                                l8c.K1(k8cVar7, l8c.J == k8cVar7, -1, null);
                            }
                        }
                    }
                    l8c.x1(true, false);
                    Collections.sort(l8c.F, new zfa((byte) 16));
                    if (z2) {
                        j38.e().k(j38.x4, new Object[0]);
                    }
                    x57 e0 = x57.e0(i3);
                    SharedPreferences.Editor edit = a.b.getSharedPreferences("emojithemes_config_" + i3, 0).edit();
                    edit.putInt("count", arrayList.size());
                    for (int i9 = 0; i9 < arrayList.size(); i9++) {
                        TLRPC.TL_theme tL_theme2 = (TLRPC.TL_theme) arrayList.get(i9);
                        SerializedData serializedData = new SerializedData(tL_theme2.getObjectSize());
                        tL_theme2.serializeToStream(serializedData);
                        edit.putString("theme_" + i9, Utilities.f(serializedData.toByteArray()));
                    }
                    edit.apply();
                    if (arrayList.isEmpty()) {
                        e0.E0.clear();
                        j38.e().k(j38.d5, new Object[0]);
                        break;
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(new bj2(h64.b(i3)));
                        for (int i10 = 0; i10 < arrayList.size(); i10++) {
                            h64 c = h64.c(i3, (TLRPC.TL_theme) arrayList.get(i10));
                            bj2 bj2Var = new bj2(c);
                            if (c.f.size() >= 4) {
                                arrayList4.add(bj2Var);
                            }
                        }
                        oj2.s.b(new ks(e0, arrayList4, i3));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ be6(TLObject tLObject, int i, byte b) {
        this.a = b;
        this.b = tLObject;
        this.c = i;
    }
}
