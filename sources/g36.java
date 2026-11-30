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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g36 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ int c;

    public /* synthetic */ g36(int i, TLObject tLObject) {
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
        String q0;
        wrb wrbVar;
        TLRPC.WallPaperSettings wallPaperSettings;
        switch (this.a) {
            case 0:
                TLObject tLObject = this.b;
                int i = this.c;
                String str = LaunchActivity.C1;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    qu6.d0(i).H0(false, true, null);
                    break;
                }
                break;
            case 1:
                TLObject tLObject2 = this.b;
                int i2 = this.c;
                String str2 = LaunchActivity.C1;
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    qu6.d0(i2).H0(false, true, null);
                    break;
                }
                break;
            default:
                int i3 = this.c;
                TLObject tLObject3 = this.b;
                xrb.C[i3] = false;
                if (tLObject3 instanceof TL_account.TL_themes) {
                    TL_account.TL_themes tL_themes = (TL_account.TL_themes) tLObject3;
                    xrb.E[i3] = tL_themes.hash;
                    xrb.D[i3] = (int) (System.currentTimeMillis() / 1000);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    int size = xrb.F.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        wrb wrbVar2 = (wrb) xrb.F.get(i4);
                        if (wrbVar2.G != null && wrbVar2.F == i3) {
                            arrayList2.add(wrbVar2);
                        } else if (wrbVar2.c0 != null) {
                            for (int i5 = 0; i5 < wrbVar2.c0.size(); i5++) {
                                vrb vrbVar = (vrb) wrbVar2.c0.get(i5);
                                if (vrbVar.r != null && vrbVar.t == i3) {
                                    arrayList2.add(vrbVar);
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
                                HashMap hashMap = xrb.H;
                                wrb wrbVar3 = (wrb) hashMap.get(str3);
                                if (wrbVar3 == null) {
                                    wrbVar3 = new wrb();
                                    wrbVar3.F = i3;
                                    wrbVar3.b = new File(a.h(), str3.concat(".attheme")).getAbsolutePath();
                                    xrb.F.add(wrbVar3);
                                    xrb.G.add(wrbVar3);
                                    z2 = true;
                                } else {
                                    arrayList2.remove(wrbVar3);
                                }
                                wrbVar3.a = tL_theme.title;
                                wrbVar3.G = tL_theme;
                                hashMap.put(wrbVar3.k(), wrbVar3);
                            } else {
                                for (int i7 = 0; i7 < tL_theme.settings.size(); i7++) {
                                    TLRPC.ThemeSettings themeSettings = tL_theme.settings.get(i7);
                                    if (themeSettings != null && (q0 = xrb.q0(themeSettings)) != null && (wrbVar = (wrb) xrb.H.get(q0)) != null && wrbVar.c0 != null) {
                                        vrb vrbVar2 = (vrb) wrbVar.d0.get(tL_theme.id);
                                        if (vrbVar2 != null) {
                                            if (!wrb.a(vrbVar2, themeSettings)) {
                                                wrb.g(vrbVar2, themeSettings);
                                                wrb wrbVar4 = xrb.I;
                                                if (wrbVar4 == wrbVar && wrbVar4.Z == vrbVar2.a) {
                                                    xrb.r1(false, false);
                                                    wrb wrbVar5 = xrb.I;
                                                    xrb.I1(wrbVar5, xrb.J == wrbVar5, -1, null);
                                                }
                                                z2 = true;
                                            }
                                            TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                                            vrbVar2.q = (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null || !wallPaperSettings.motion) ? false : true;
                                            arrayList2.remove(vrbVar2);
                                        } else {
                                            vrbVar2 = wrbVar.d(tL_theme, i3, i7);
                                            TextUtils.isEmpty(vrbVar2.o);
                                        }
                                        vrbVar2.z = tL_theme.isDefault;
                                    }
                                }
                            }
                        }
                    }
                    int size3 = arrayList2.size();
                    for (int i8 = 0; i8 < size3; i8++) {
                        Object obj = arrayList2.get(i8);
                        if (obj instanceof wrb) {
                            wrb wrbVar6 = (wrb) obj;
                            wrbVar6.s();
                            xrb.G.remove(wrbVar6);
                            HashMap hashMap2 = xrb.H;
                            hashMap2.remove(wrbVar6.a);
                            srb srbVar = wrbVar6.j0;
                            if (srbVar != null) {
                                srbVar.a();
                            }
                            xrb.F.remove(wrbVar6);
                            new File(wrbVar6.b).delete();
                            if (xrb.K == wrbVar6) {
                                xrb.K = xrb.L;
                            } else if (xrb.J == wrbVar6) {
                                xrb.J = (wrb) hashMap2.get("Dark Blue");
                                z = true;
                                if (xrb.I == wrbVar6) {
                                    xrb.t(z ? xrb.J : xrb.K, true, z);
                                }
                            }
                            z = false;
                            if (xrb.I == wrbVar6) {
                            }
                        } else if (obj instanceof vrb) {
                            vrb vrbVar3 = (vrb) obj;
                            if (xrb.j0(vrbVar3.b, vrbVar3, false) && xrb.I == vrbVar3.b) {
                                xrb.r1(false, false);
                                wrb wrbVar7 = xrb.I;
                                xrb.I1(wrbVar7, xrb.J == wrbVar7, -1, null);
                            }
                        }
                    }
                    xrb.w1(true, false);
                    Collections.sort(xrb.F, new ara((byte) 7));
                    if (z2) {
                        lq7.e().k(lq7.r4, new Object[0]);
                    }
                    qu6 d0 = qu6.d0(i3);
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
                        d0.B0.clear();
                        lq7.e().k(lq7.X4, new Object[0]);
                        break;
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(new xe2(qz3.b(i3)));
                        for (int i10 = 0; i10 < arrayList.size(); i10++) {
                            qz3 c = qz3.c(i3, (TLRPC.TL_theme) arrayList.get(i10));
                            xe2 xe2Var = new xe2(c);
                            if (c.f.size() >= 4) {
                                arrayList4.add(xe2Var);
                            }
                        }
                        kf2.s.c(new jq(d0, arrayList4, i3));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ g36(TLObject tLObject, int i, byte b) {
        this.a = b;
        this.b = tLObject;
        this.c = i;
    }
}
