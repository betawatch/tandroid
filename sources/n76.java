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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n76 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ int c;

    public /* synthetic */ n76(int i, TLObject tLObject) {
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
        byb bybVar;
        TLRPC.WallPaperSettings wallPaperSettings;
        switch (this.a) {
            case 0:
                TLObject tLObject = this.b;
                int i = this.c;
                String str = LaunchActivity.D1;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    py6.d0(i).H0(false, true, null);
                    break;
                }
                break;
            case 1:
                TLObject tLObject2 = this.b;
                int i2 = this.c;
                String str2 = LaunchActivity.D1;
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    py6.d0(i2).H0(false, true, null);
                    break;
                }
                break;
            default:
                int i3 = this.c;
                TLObject tLObject3 = this.b;
                cyb.C[i3] = false;
                if (tLObject3 instanceof TL_account.TL_themes) {
                    TL_account.TL_themes tL_themes = (TL_account.TL_themes) tLObject3;
                    cyb.E[i3] = tL_themes.hash;
                    cyb.D[i3] = (int) (System.currentTimeMillis() / 1000);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    int size = cyb.F.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        byb bybVar2 = (byb) cyb.F.get(i4);
                        if (bybVar2.G != null && bybVar2.F == i3) {
                            arrayList2.add(bybVar2);
                        } else if (bybVar2.c0 != null) {
                            for (int i5 = 0; i5 < bybVar2.c0.size(); i5++) {
                                ayb aybVar = (ayb) bybVar2.c0.get(i5);
                                if (aybVar.r != null && aybVar.t == i3) {
                                    arrayList2.add(aybVar);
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
                                HashMap hashMap = cyb.H;
                                byb bybVar3 = (byb) hashMap.get(str3);
                                if (bybVar3 == null) {
                                    bybVar3 = new byb();
                                    bybVar3.F = i3;
                                    bybVar3.b = new File(a.h(), str3.concat(".attheme")).getAbsolutePath();
                                    cyb.F.add(bybVar3);
                                    cyb.G.add(bybVar3);
                                    z2 = true;
                                } else {
                                    arrayList2.remove(bybVar3);
                                }
                                bybVar3.a = tL_theme.title;
                                bybVar3.G = tL_theme;
                                hashMap.put(bybVar3.k(), bybVar3);
                            } else {
                                for (int i7 = 0; i7 < tL_theme.settings.size(); i7++) {
                                    TLRPC.ThemeSettings themeSettings = tL_theme.settings.get(i7);
                                    if (themeSettings != null && (o0 = cyb.o0(themeSettings)) != null && (bybVar = (byb) cyb.H.get(o0)) != null && bybVar.c0 != null) {
                                        ayb aybVar2 = (ayb) bybVar.d0.get(tL_theme.id);
                                        if (aybVar2 != null) {
                                            if (!byb.a(aybVar2, themeSettings)) {
                                                byb.g(aybVar2, themeSettings);
                                                byb bybVar4 = cyb.I;
                                                if (bybVar4 == bybVar && bybVar4.Z == aybVar2.a) {
                                                    cyb.r1(false, false);
                                                    byb bybVar5 = cyb.I;
                                                    cyb.J1(bybVar5, cyb.J == bybVar5, -1, null);
                                                }
                                                z2 = true;
                                            }
                                            TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                                            aybVar2.q = (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null || !wallPaperSettings.motion) ? false : true;
                                            arrayList2.remove(aybVar2);
                                        } else {
                                            aybVar2 = bybVar.d(tL_theme, i3, i7);
                                            TextUtils.isEmpty(aybVar2.o);
                                        }
                                        aybVar2.z = tL_theme.isDefault;
                                    }
                                }
                            }
                        }
                    }
                    int size3 = arrayList2.size();
                    for (int i8 = 0; i8 < size3; i8++) {
                        Object obj = arrayList2.get(i8);
                        if (obj instanceof byb) {
                            byb bybVar6 = (byb) obj;
                            bybVar6.s();
                            cyb.G.remove(bybVar6);
                            HashMap hashMap2 = cyb.H;
                            hashMap2.remove(bybVar6.a);
                            xxb xxbVar = bybVar6.j0;
                            if (xxbVar != null) {
                                xxbVar.a();
                            }
                            cyb.F.remove(bybVar6);
                            new File(bybVar6.b).delete();
                            if (cyb.K == bybVar6) {
                                cyb.K = cyb.L;
                            } else if (cyb.J == bybVar6) {
                                cyb.J = (byb) hashMap2.get("Dark Blue");
                                z = true;
                                if (cyb.I == bybVar6) {
                                    cyb.q(z ? cyb.J : cyb.K, true, z);
                                }
                            }
                            z = false;
                            if (cyb.I == bybVar6) {
                            }
                        } else if (obj instanceof ayb) {
                            ayb aybVar3 = (ayb) obj;
                            if (cyb.h0(aybVar3.b, aybVar3, false) && cyb.I == aybVar3.b) {
                                cyb.r1(false, false);
                                byb bybVar7 = cyb.I;
                                cyb.J1(bybVar7, cyb.J == bybVar7, -1, null);
                            }
                        }
                    }
                    cyb.w1(true, false);
                    Collections.sort(cyb.F, new nna((byte) 10));
                    if (z2) {
                        rv7.e().k(rv7.t4, new Object[0]);
                    }
                    py6 d0 = py6.d0(i3);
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
                        rv7.e().k(rv7.Z4, new Object[0]);
                        break;
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(new ug2(e24.b(i3)));
                        for (int i10 = 0; i10 < arrayList.size(); i10++) {
                            e24 c = e24.c(i3, (TLRPC.TL_theme) arrayList.get(i10));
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

    public /* synthetic */ n76(TLObject tLObject, int i, byte b) {
        this.a = b;
        this.b = tLObject;
        this.c = i;
    }
}
