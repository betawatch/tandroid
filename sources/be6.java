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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
        c7c c7cVar;
        TLRPC.WallPaperSettings wallPaperSettings;
        switch (this.a) {
            case 0:
                TLObject tLObject = this.b;
                int i = this.c;
                String str = LaunchActivity.I1;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    i57.e0(i).I0(false, true, null);
                    break;
                }
                break;
            case 1:
                TLObject tLObject2 = this.b;
                int i2 = this.c;
                String str2 = LaunchActivity.I1;
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    i57.e0(i2).I0(false, true, null);
                    break;
                }
                break;
            default:
                int i3 = this.c;
                TLObject tLObject3 = this.b;
                d7c.C[i3] = false;
                if (tLObject3 instanceof TL_account.TL_themes) {
                    TL_account.TL_themes tL_themes = (TL_account.TL_themes) tLObject3;
                    d7c.E[i3] = tL_themes.hash;
                    d7c.D[i3] = (int) (System.currentTimeMillis() / 1000);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    int size = d7c.F.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        c7c c7cVar2 = (c7c) d7c.F.get(i4);
                        if (c7cVar2.J != null && c7cVar2.I == i3) {
                            arrayList2.add(c7cVar2);
                        } else if (c7cVar2.f0 != null) {
                            for (int i5 = 0; i5 < c7cVar2.f0.size(); i5++) {
                                b7c b7cVar = (b7c) c7cVar2.f0.get(i5);
                                if (b7cVar.r != null && b7cVar.t == i3) {
                                    arrayList2.add(b7cVar);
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
                                HashMap hashMap = d7c.H;
                                c7c c7cVar3 = (c7c) hashMap.get(str3);
                                if (c7cVar3 == null) {
                                    c7cVar3 = new c7c();
                                    c7cVar3.I = i3;
                                    c7cVar3.b = new File(a.h(), str3.concat(".attheme")).getAbsolutePath();
                                    d7c.F.add(c7cVar3);
                                    d7c.G.add(c7cVar3);
                                    z2 = true;
                                } else {
                                    arrayList2.remove(c7cVar3);
                                }
                                c7cVar3.a = tL_theme.title;
                                c7cVar3.J = tL_theme;
                                hashMap.put(c7cVar3.k(), c7cVar3);
                            } else {
                                for (int i7 = 0; i7 < tL_theme.settings.size(); i7++) {
                                    TLRPC.ThemeSettings themeSettings = tL_theme.settings.get(i7);
                                    if (themeSettings != null && (p0 = d7c.p0(themeSettings)) != null && (c7cVar = (c7c) d7c.H.get(p0)) != null && c7cVar.f0 != null) {
                                        b7c b7cVar2 = (b7c) c7cVar.g0.get(tL_theme.id);
                                        if (b7cVar2 != null) {
                                            if (!c7c.a(b7cVar2, themeSettings)) {
                                                c7c.g(b7cVar2, themeSettings);
                                                c7c c7cVar4 = d7c.I;
                                                if (c7cVar4 == c7cVar && c7cVar4.c0 == b7cVar2.a) {
                                                    d7c.s1(false, false);
                                                    c7c c7cVar5 = d7c.I;
                                                    d7c.K1(c7cVar5, d7c.J == c7cVar5, -1, null);
                                                }
                                                z2 = true;
                                            }
                                            TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                                            b7cVar2.q = (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null || !wallPaperSettings.motion) ? false : true;
                                            arrayList2.remove(b7cVar2);
                                        } else {
                                            b7cVar2 = c7cVar.d(tL_theme, i3, i7);
                                            TextUtils.isEmpty(b7cVar2.o);
                                        }
                                        b7cVar2.z = tL_theme.isDefault;
                                    }
                                }
                            }
                        }
                    }
                    int size3 = arrayList2.size();
                    for (int i8 = 0; i8 < size3; i8++) {
                        Object obj = arrayList2.get(i8);
                        if (obj instanceof c7c) {
                            c7c c7cVar6 = (c7c) obj;
                            c7cVar6.s();
                            d7c.G.remove(c7cVar6);
                            HashMap hashMap2 = d7c.H;
                            hashMap2.remove(c7cVar6.a);
                            y6c y6cVar = c7cVar6.m0;
                            if (y6cVar != null) {
                                y6cVar.a();
                            }
                            d7c.F.remove(c7cVar6);
                            new File(c7cVar6.b).delete();
                            if (d7c.K == c7cVar6) {
                                d7c.K = d7c.L;
                            } else if (d7c.J == c7cVar6) {
                                d7c.J = (c7c) hashMap2.get("Dark Blue");
                                z = true;
                                if (d7c.I == c7cVar6) {
                                    d7c.q(z ? d7c.J : d7c.K, true, z);
                                }
                            }
                            z = false;
                            if (d7c.I == c7cVar6) {
                            }
                        } else if (obj instanceof b7c) {
                            b7c b7cVar3 = (b7c) obj;
                            if (d7c.i0(b7cVar3.b, b7cVar3, false) && d7c.I == b7cVar3.b) {
                                d7c.s1(false, false);
                                c7c c7cVar7 = d7c.I;
                                d7c.K1(c7cVar7, d7c.J == c7cVar7, -1, null);
                            }
                        }
                    }
                    d7c.x1(true, false);
                    Collections.sort(d7c.F, new zea((byte) 16));
                    if (z2) {
                        v28.e().k(v28.x4, new Object[0]);
                    }
                    i57 e0 = i57.e0(i3);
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
                        v28.e().k(v28.d5, new Object[0]);
                        break;
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(new zi2(f64.b(i3)));
                        for (int i10 = 0; i10 < arrayList.size(); i10++) {
                            f64 c = f64.c(i3, (TLRPC.TL_theme) arrayList.get(i10));
                            zi2 zi2Var = new zi2(c);
                            if (c.f.size() >= 4) {
                                arrayList4.add(zi2Var);
                            }
                        }
                        mj2.s.b(new ks(e0, arrayList4, i3));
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
