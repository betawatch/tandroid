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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d26 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ int c;

    public /* synthetic */ d26(int i, TLObject tLObject) {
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
        oqb oqbVar;
        TLRPC.WallPaperSettings wallPaperSettings;
        switch (this.a) {
            case 0:
                TLObject tLObject = this.b;
                int i = this.c;
                String str = LaunchActivity.C1;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    ot6.d0(i).H0(false, true, null);
                    break;
                }
                break;
            case 1:
                TLObject tLObject2 = this.b;
                int i2 = this.c;
                String str2 = LaunchActivity.C1;
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    ot6.d0(i2).H0(false, true, null);
                    break;
                }
                break;
            default:
                int i3 = this.c;
                TLObject tLObject3 = this.b;
                pqb.C[i3] = false;
                if (tLObject3 instanceof TL_account.TL_themes) {
                    TL_account.TL_themes tL_themes = (TL_account.TL_themes) tLObject3;
                    pqb.E[i3] = tL_themes.hash;
                    pqb.D[i3] = (int) (System.currentTimeMillis() / 1000);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    int size = pqb.F.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        oqb oqbVar2 = (oqb) pqb.F.get(i4);
                        if (oqbVar2.G != null && oqbVar2.F == i3) {
                            arrayList2.add(oqbVar2);
                        } else if (oqbVar2.c0 != null) {
                            for (int i5 = 0; i5 < oqbVar2.c0.size(); i5++) {
                                nqb nqbVar = (nqb) oqbVar2.c0.get(i5);
                                if (nqbVar.r != null && nqbVar.t == i3) {
                                    arrayList2.add(nqbVar);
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
                                HashMap hashMap = pqb.H;
                                oqb oqbVar3 = (oqb) hashMap.get(str3);
                                if (oqbVar3 == null) {
                                    oqbVar3 = new oqb();
                                    oqbVar3.F = i3;
                                    oqbVar3.b = new File(a.h(), str3.concat(".attheme")).getAbsolutePath();
                                    pqb.F.add(oqbVar3);
                                    pqb.G.add(oqbVar3);
                                    z2 = true;
                                } else {
                                    arrayList2.remove(oqbVar3);
                                }
                                oqbVar3.a = tL_theme.title;
                                oqbVar3.G = tL_theme;
                                hashMap.put(oqbVar3.k(), oqbVar3);
                            } else {
                                for (int i7 = 0; i7 < tL_theme.settings.size(); i7++) {
                                    TLRPC.ThemeSettings themeSettings = tL_theme.settings.get(i7);
                                    if (themeSettings != null && (q0 = pqb.q0(themeSettings)) != null && (oqbVar = (oqb) pqb.H.get(q0)) != null && oqbVar.c0 != null) {
                                        nqb nqbVar2 = (nqb) oqbVar.d0.get(tL_theme.id);
                                        if (nqbVar2 != null) {
                                            if (!oqb.a(nqbVar2, themeSettings)) {
                                                oqb.g(nqbVar2, themeSettings);
                                                oqb oqbVar4 = pqb.I;
                                                if (oqbVar4 == oqbVar && oqbVar4.Z == nqbVar2.a) {
                                                    pqb.r1(false, false);
                                                    oqb oqbVar5 = pqb.I;
                                                    pqb.I1(oqbVar5, pqb.J == oqbVar5, -1, null);
                                                }
                                                z2 = true;
                                            }
                                            TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                                            nqbVar2.q = (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null || !wallPaperSettings.motion) ? false : true;
                                            arrayList2.remove(nqbVar2);
                                        } else {
                                            nqbVar2 = oqbVar.d(tL_theme, i3, i7);
                                            TextUtils.isEmpty(nqbVar2.o);
                                        }
                                        nqbVar2.z = tL_theme.isDefault;
                                    }
                                }
                            }
                        }
                    }
                    int size3 = arrayList2.size();
                    for (int i8 = 0; i8 < size3; i8++) {
                        Object obj = arrayList2.get(i8);
                        if (obj instanceof oqb) {
                            oqb oqbVar6 = (oqb) obj;
                            oqbVar6.s();
                            pqb.G.remove(oqbVar6);
                            HashMap hashMap2 = pqb.H;
                            hashMap2.remove(oqbVar6.a);
                            jqb jqbVar = oqbVar6.j0;
                            if (jqbVar != null) {
                                jqbVar.a();
                            }
                            pqb.F.remove(oqbVar6);
                            new File(oqbVar6.b).delete();
                            if (pqb.K == oqbVar6) {
                                pqb.K = pqb.L;
                            } else if (pqb.J == oqbVar6) {
                                pqb.J = (oqb) hashMap2.get("Dark Blue");
                                z = true;
                                if (pqb.I == oqbVar6) {
                                    pqb.t(z ? pqb.J : pqb.K, true, z);
                                }
                            }
                            z = false;
                            if (pqb.I == oqbVar6) {
                            }
                        } else if (obj instanceof nqb) {
                            nqb nqbVar3 = (nqb) obj;
                            if (pqb.j0(nqbVar3.b, nqbVar3, false) && pqb.I == nqbVar3.b) {
                                pqb.r1(false, false);
                                oqb oqbVar7 = pqb.I;
                                pqb.I1(oqbVar7, pqb.J == oqbVar7, -1, null);
                            }
                        }
                    }
                    pqb.w1(true, false);
                    Collections.sort(pqb.F, new spa((byte) 7));
                    if (z2) {
                        ep7.e().k(ep7.r4, new Object[0]);
                    }
                    ot6 d0 = ot6.d0(i3);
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
                        ep7.e().k(ep7.X4, new Object[0]);
                        break;
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(new we2(nz3.b(i3)));
                        for (int i10 = 0; i10 < arrayList.size(); i10++) {
                            nz3 c = nz3.c(i3, (TLRPC.TL_theme) arrayList.get(i10));
                            we2 we2Var = new we2(c);
                            if (c.f.size() >= 4) {
                                arrayList4.add(we2Var);
                            }
                        }
                        jf2.s.c(new jq(d0, arrayList4, i3));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ d26(TLObject tLObject, int i, byte b) {
        this.a = b;
        this.b = tLObject;
        this.c = i;
    }
}
