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
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ud6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ int c;

    public /* synthetic */ ud6(int i, TLObject tLObject) {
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
        eqd eqdVar;
        TLRPC.WallPaperSettings wallPaperSettings;
        switch (this.a) {
            case 0:
                TLObject tLObject = this.b;
                int i = this.c;
                String str = LaunchActivity.I1;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    c57.e0(i).I0(false, true, null);
                    break;
                }
                break;
            case 1:
                TLObject tLObject2 = this.b;
                int i2 = this.c;
                String str2 = LaunchActivity.I1;
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    c57.e0(i2).I0(false, true, null);
                    break;
                }
                break;
            default:
                int i3 = this.c;
                TLObject tLObject3 = this.b;
                fqd.C[i3] = false;
                if (tLObject3 instanceof mgc) {
                    mgc mgcVar = (mgc) tLObject3;
                    fqd.E[i3] = mgcVar.hash;
                    fqd.D[i3] = (int) (System.currentTimeMillis() / 1000);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    int size = fqd.F.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        eqd eqdVar2 = (eqd) fqd.F.get(i4);
                        if (eqdVar2.J != null && eqdVar2.I == i3) {
                            arrayList2.add(eqdVar2);
                        } else if (eqdVar2.f0 != null) {
                            for (int i5 = 0; i5 < eqdVar2.f0.size(); i5++) {
                                dqd dqdVar = (dqd) eqdVar2.f0.get(i5);
                                if (dqdVar.r != null && dqdVar.t == i3) {
                                    arrayList2.add(dqdVar);
                                }
                            }
                        }
                    }
                    int size2 = mgcVar.themes.size();
                    boolean z2 = false;
                    for (int i6 = 0; i6 < size2; i6++) {
                        TLRPC.TL_theme tL_theme = mgcVar.themes.get(i6);
                        if (tL_theme != null) {
                            if (tL_theme.isDefault) {
                                arrayList.add(tL_theme);
                            }
                            ArrayList<TLRPC.ThemeSettings> arrayList3 = tL_theme.settings;
                            if (arrayList3 == null || arrayList3.size() <= 0) {
                                String str3 = "remote" + tL_theme.id;
                                HashMap hashMap = fqd.H;
                                eqd eqdVar3 = (eqd) hashMap.get(str3);
                                if (eqdVar3 == null) {
                                    eqdVar3 = new eqd();
                                    eqdVar3.I = i3;
                                    eqdVar3.b = new File(a.h(), str3.concat(".attheme")).getAbsolutePath();
                                    fqd.F.add(eqdVar3);
                                    fqd.G.add(eqdVar3);
                                    z2 = true;
                                } else {
                                    arrayList2.remove(eqdVar3);
                                }
                                eqdVar3.a = tL_theme.title;
                                eqdVar3.J = tL_theme;
                                hashMap.put(eqdVar3.k(), eqdVar3);
                            } else {
                                for (int i7 = 0; i7 < tL_theme.settings.size(); i7++) {
                                    TLRPC.ThemeSettings themeSettings = tL_theme.settings.get(i7);
                                    if (themeSettings != null && (p0 = fqd.p0(themeSettings)) != null && (eqdVar = (eqd) fqd.H.get(p0)) != null && eqdVar.f0 != null) {
                                        dqd dqdVar2 = (dqd) eqdVar.g0.get(tL_theme.id);
                                        if (dqdVar2 != null) {
                                            if (!eqd.a(dqdVar2, themeSettings)) {
                                                eqd.g(dqdVar2, themeSettings);
                                                eqd eqdVar4 = fqd.I;
                                                if (eqdVar4 == eqdVar && eqdVar4.c0 == dqdVar2.a) {
                                                    fqd.s1(false, false);
                                                    eqd eqdVar5 = fqd.I;
                                                    fqd.K1(eqdVar5, fqd.J == eqdVar5, -1, null);
                                                }
                                                z2 = true;
                                            }
                                            TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                                            dqdVar2.q = (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null || !wallPaperSettings.motion) ? false : true;
                                            arrayList2.remove(dqdVar2);
                                        } else {
                                            dqdVar2 = eqdVar.d(tL_theme, i3, i7);
                                            TextUtils.isEmpty(dqdVar2.o);
                                        }
                                        dqdVar2.z = tL_theme.isDefault;
                                    }
                                }
                            }
                        }
                    }
                    int size3 = arrayList2.size();
                    for (int i8 = 0; i8 < size3; i8++) {
                        Object obj = arrayList2.get(i8);
                        if (obj instanceof eqd) {
                            eqd eqdVar6 = (eqd) obj;
                            eqdVar6.s();
                            fqd.G.remove(eqdVar6);
                            HashMap hashMap2 = fqd.H;
                            hashMap2.remove(eqdVar6.a);
                            aqd aqdVar = eqdVar6.m0;
                            if (aqdVar != null) {
                                aqdVar.a();
                            }
                            fqd.F.remove(eqdVar6);
                            new File(eqdVar6.b).delete();
                            if (fqd.K == eqdVar6) {
                                fqd.K = fqd.L;
                            } else if (fqd.J == eqdVar6) {
                                fqd.J = (eqd) hashMap2.get("Dark Blue");
                                z = true;
                                if (fqd.I == eqdVar6) {
                                    fqd.q(z ? fqd.J : fqd.K, true, z);
                                }
                            }
                            z = false;
                            if (fqd.I == eqdVar6) {
                            }
                        } else if (obj instanceof dqd) {
                            dqd dqdVar3 = (dqd) obj;
                            if (fqd.i0(dqdVar3.b, dqdVar3, false) && fqd.I == dqdVar3.b) {
                                fqd.s1(false, false);
                                eqd eqdVar7 = fqd.I;
                                fqd.K1(eqdVar7, fqd.J == eqdVar7, -1, null);
                            }
                        }
                    }
                    fqd.x1(true, false);
                    Collections.sort(fqd.F, new sea((byte) 16));
                    if (z2) {
                        q28.e().k(q28.x4, new Object[0]);
                    }
                    c57 e0 = c57.e0(i3);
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
                        q28.e().k(q28.d5, new Object[0]);
                        break;
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(new ri2(a64.b(i3)));
                        for (int i10 = 0; i10 < arrayList.size(); i10++) {
                            a64 c = a64.c(i3, (TLRPC.TL_theme) arrayList.get(i10));
                            ri2 ri2Var = new ri2(c);
                            if (c.f.size() >= 4) {
                                arrayList4.add(ri2Var);
                            }
                        }
                        ej2.s.b(new is(e0, arrayList4, i3));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ud6(TLObject tLObject, int i, byte b) {
        this.a = b;
        this.b = tLObject;
        this.c = i;
    }
}
