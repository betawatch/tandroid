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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e46 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ int c;

    public /* synthetic */ e46(int i, TLObject tLObject) {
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
        btb btbVar;
        TLRPC.WallPaperSettings wallPaperSettings;
        switch (this.a) {
            case 0:
                TLObject tLObject = this.b;
                int i = this.c;
                String str = LaunchActivity.C1;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    ov6.d0(i).H0(false, true, null);
                    break;
                }
                break;
            case 1:
                TLObject tLObject2 = this.b;
                int i2 = this.c;
                String str2 = LaunchActivity.C1;
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    ov6.d0(i2).H0(false, true, null);
                    break;
                }
                break;
            default:
                int i3 = this.c;
                TLObject tLObject3 = this.b;
                ctb.C[i3] = false;
                if (tLObject3 instanceof TL_account.TL_themes) {
                    TL_account.TL_themes tL_themes = (TL_account.TL_themes) tLObject3;
                    ctb.E[i3] = tL_themes.hash;
                    ctb.D[i3] = (int) (System.currentTimeMillis() / 1000);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    int size = ctb.F.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        btb btbVar2 = (btb) ctb.F.get(i4);
                        if (btbVar2.G != null && btbVar2.F == i3) {
                            arrayList2.add(btbVar2);
                        } else if (btbVar2.c0 != null) {
                            for (int i5 = 0; i5 < btbVar2.c0.size(); i5++) {
                                atb atbVar = (atb) btbVar2.c0.get(i5);
                                if (atbVar.r != null && atbVar.t == i3) {
                                    arrayList2.add(atbVar);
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
                                HashMap hashMap = ctb.H;
                                btb btbVar3 = (btb) hashMap.get(str3);
                                if (btbVar3 == null) {
                                    btbVar3 = new btb();
                                    btbVar3.F = i3;
                                    btbVar3.b = new File(a.h(), str3.concat(".attheme")).getAbsolutePath();
                                    ctb.F.add(btbVar3);
                                    ctb.G.add(btbVar3);
                                    z2 = true;
                                } else {
                                    arrayList2.remove(btbVar3);
                                }
                                btbVar3.a = tL_theme.title;
                                btbVar3.G = tL_theme;
                                hashMap.put(btbVar3.k(), btbVar3);
                            } else {
                                for (int i7 = 0; i7 < tL_theme.settings.size(); i7++) {
                                    TLRPC.ThemeSettings themeSettings = tL_theme.settings.get(i7);
                                    if (themeSettings != null && (q0 = ctb.q0(themeSettings)) != null && (btbVar = (btb) ctb.H.get(q0)) != null && btbVar.c0 != null) {
                                        atb atbVar2 = (atb) btbVar.d0.get(tL_theme.id);
                                        if (atbVar2 != null) {
                                            if (!btb.a(atbVar2, themeSettings)) {
                                                btb.g(atbVar2, themeSettings);
                                                btb btbVar4 = ctb.I;
                                                if (btbVar4 == btbVar && btbVar4.Z == atbVar2.a) {
                                                    ctb.r1(false, false);
                                                    btb btbVar5 = ctb.I;
                                                    ctb.I1(btbVar5, ctb.J == btbVar5, -1, null);
                                                }
                                                z2 = true;
                                            }
                                            TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                                            atbVar2.q = (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null || !wallPaperSettings.motion) ? false : true;
                                            arrayList2.remove(atbVar2);
                                        } else {
                                            atbVar2 = btbVar.d(tL_theme, i3, i7);
                                            TextUtils.isEmpty(atbVar2.o);
                                        }
                                        atbVar2.z = tL_theme.isDefault;
                                    }
                                }
                            }
                        }
                    }
                    int size3 = arrayList2.size();
                    for (int i8 = 0; i8 < size3; i8++) {
                        Object obj = arrayList2.get(i8);
                        if (obj instanceof btb) {
                            btb btbVar6 = (btb) obj;
                            btbVar6.s();
                            ctb.G.remove(btbVar6);
                            HashMap hashMap2 = ctb.H;
                            hashMap2.remove(btbVar6.a);
                            xsb xsbVar = btbVar6.j0;
                            if (xsbVar != null) {
                                xsbVar.a();
                            }
                            ctb.F.remove(btbVar6);
                            new File(btbVar6.b).delete();
                            if (ctb.K == btbVar6) {
                                ctb.K = ctb.L;
                            } else if (ctb.J == btbVar6) {
                                ctb.J = (btb) hashMap2.get("Dark Blue");
                                z = true;
                                if (ctb.I == btbVar6) {
                                    ctb.t(z ? ctb.J : ctb.K, true, z);
                                }
                            }
                            z = false;
                            if (ctb.I == btbVar6) {
                            }
                        } else if (obj instanceof atb) {
                            atb atbVar3 = (atb) obj;
                            if (ctb.j0(atbVar3.b, atbVar3, false) && ctb.I == atbVar3.b) {
                                ctb.r1(false, false);
                                btb btbVar7 = ctb.I;
                                ctb.I1(btbVar7, ctb.J == btbVar7, -1, null);
                            }
                        }
                    }
                    ctb.w1(true, false);
                    Collections.sort(ctb.F, new esa((byte) 7));
                    if (z2) {
                        nr7.e().k(nr7.r4, new Object[0]);
                    }
                    ov6 d0 = ov6.d0(i3);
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
                        nr7.e().k(nr7.X4, new Object[0]);
                        break;
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(new qf2(n04.b(i3)));
                        for (int i10 = 0; i10 < arrayList.size(); i10++) {
                            n04 c = n04.c(i3, (TLRPC.TL_theme) arrayList.get(i10));
                            qf2 qf2Var = new qf2(c);
                            if (c.f.size() >= 4) {
                                arrayList4.add(qf2Var);
                            }
                        }
                        dg2.s.c(new iq(d0, arrayList4, i3));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ e46(TLObject tLObject, int i, byte b) {
        this.a = b;
        this.b = tLObject;
        this.c = i;
    }
}
