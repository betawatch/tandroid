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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o76 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ int c;

    public /* synthetic */ o76(int i, TLObject tLObject) {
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
        String o0;
        dyb dybVar;
        TLRPC.WallPaperSettings wallPaperSettings;
        switch (this.a) {
            case 0:
                TLObject tLObject = this.b;
                int i = this.c;
                String str = LaunchActivity.D1;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    qy6.d0(i).H0(false, true, null);
                    break;
                }
                break;
            case 1:
                TLObject tLObject2 = this.b;
                int i2 = this.c;
                String str2 = LaunchActivity.D1;
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    qy6.d0(i2).H0(false, true, null);
                    break;
                }
                break;
            default:
                int i3 = this.c;
                TLObject tLObject3 = this.b;
                eyb.C[i3] = false;
                if (tLObject3 instanceof TL_account.TL_themes) {
                    TL_account.TL_themes tL_themes = (TL_account.TL_themes) tLObject3;
                    eyb.E[i3] = tL_themes.hash;
                    eyb.D[i3] = (int) (System.currentTimeMillis() / 1000);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    int size = eyb.F.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        dyb dybVar2 = (dyb) eyb.F.get(i4);
                        if (dybVar2.G != null && dybVar2.F == i3) {
                            arrayList2.add(dybVar2);
                        } else if (dybVar2.c0 != null) {
                            for (int i5 = 0; i5 < dybVar2.c0.size(); i5++) {
                                cyb cybVar = (cyb) dybVar2.c0.get(i5);
                                if (cybVar.r != null && cybVar.t == i3) {
                                    arrayList2.add(cybVar);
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
                                HashMap hashMap = eyb.H;
                                dyb dybVar3 = (dyb) hashMap.get(str3);
                                if (dybVar3 == null) {
                                    dybVar3 = new dyb();
                                    dybVar3.F = i3;
                                    dybVar3.b = new File(a.h(), str3.concat(".attheme")).getAbsolutePath();
                                    eyb.F.add(dybVar3);
                                    eyb.G.add(dybVar3);
                                    z2 = true;
                                } else {
                                    arrayList2.remove(dybVar3);
                                }
                                dybVar3.a = tL_theme.title;
                                dybVar3.G = tL_theme;
                                hashMap.put(dybVar3.k(), dybVar3);
                            } else {
                                for (int i7 = 0; i7 < tL_theme.settings.size(); i7++) {
                                    TLRPC.ThemeSettings themeSettings = tL_theme.settings.get(i7);
                                    if (themeSettings != null && (o0 = eyb.o0(themeSettings)) != null && (dybVar = (dyb) eyb.H.get(o0)) != null && dybVar.c0 != null) {
                                        cyb cybVar2 = (cyb) dybVar.d0.get(tL_theme.id);
                                        if (cybVar2 != null) {
                                            if (!dyb.a(cybVar2, themeSettings)) {
                                                dyb.g(cybVar2, themeSettings);
                                                dyb dybVar4 = eyb.I;
                                                if (dybVar4 == dybVar && dybVar4.Z == cybVar2.a) {
                                                    eyb.r1(false, false);
                                                    dyb dybVar5 = eyb.I;
                                                    eyb.J1(dybVar5, eyb.J == dybVar5, -1, null);
                                                }
                                                z2 = true;
                                            }
                                            TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                                            cybVar2.q = (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null || !wallPaperSettings.motion) ? false : true;
                                            arrayList2.remove(cybVar2);
                                        } else {
                                            cybVar2 = dybVar.d(tL_theme, i3, i7);
                                            TextUtils.isEmpty(cybVar2.o);
                                        }
                                        cybVar2.z = tL_theme.isDefault;
                                    }
                                }
                            }
                        }
                    }
                    int size3 = arrayList2.size();
                    for (int i8 = 0; i8 < size3; i8++) {
                        Object obj = arrayList2.get(i8);
                        if (obj instanceof dyb) {
                            dyb dybVar6 = (dyb) obj;
                            dybVar6.s();
                            eyb.G.remove(dybVar6);
                            HashMap hashMap2 = eyb.H;
                            hashMap2.remove(dybVar6.a);
                            zxb zxbVar = dybVar6.j0;
                            if (zxbVar != null) {
                                zxbVar.a();
                            }
                            eyb.F.remove(dybVar6);
                            new File(dybVar6.b).delete();
                            if (eyb.K == dybVar6) {
                                eyb.K = eyb.L;
                            } else if (eyb.J == dybVar6) {
                                eyb.J = (dyb) hashMap2.get("Dark Blue");
                                z = true;
                                if (eyb.I == dybVar6) {
                                    eyb.q(z ? eyb.J : eyb.K, true, z);
                                }
                            }
                            z = false;
                            if (eyb.I == dybVar6) {
                            }
                        } else if (obj instanceof cyb) {
                            cyb cybVar3 = (cyb) obj;
                            if (eyb.h0(cybVar3.b, cybVar3, false) && eyb.I == cybVar3.b) {
                                eyb.r1(false, false);
                                dyb dybVar7 = eyb.I;
                                eyb.J1(dybVar7, eyb.J == dybVar7, -1, null);
                            }
                        }
                    }
                    eyb.w1(true, false);
                    Collections.sort(eyb.F, new ona((byte) 10));
                    if (z2) {
                        sv7.e().k(sv7.t4, new Object[0]);
                    }
                    qy6 d0 = qy6.d0(i3);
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
                        sv7.e().k(sv7.Z4, new Object[0]);
                        break;
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(new ug2(f24.b(i3)));
                        for (int i10 = 0; i10 < arrayList.size(); i10++) {
                            f24 c = f24.c(i3, (TLRPC.TL_theme) arrayList.get(i10));
                            ug2 ug2Var = new ug2(c);
                            if (c.f.size() >= 4) {
                                arrayList4.add(ug2Var);
                            }
                        }
                        hh2.s.b(new jr(d0, arrayList4, i3));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ o76(TLObject tLObject, int i, byte b) {
        this.a = b;
        this.b = tLObject;
        this.c = i;
    }
}
