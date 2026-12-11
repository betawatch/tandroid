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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class p66 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ int c;

    public /* synthetic */ p66(int i, TLObject tLObject) {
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
        iwb iwbVar;
        TLRPC.WallPaperSettings wallPaperSettings;
        switch (this.a) {
            case 0:
                TLObject tLObject = this.b;
                int i = this.c;
                String str = LaunchActivity.D1;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    rx6.d0(i).H0(false, true, null);
                    break;
                }
                break;
            case 1:
                TLObject tLObject2 = this.b;
                int i2 = this.c;
                String str2 = LaunchActivity.D1;
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    rx6.d0(i2).H0(false, true, null);
                    break;
                }
                break;
            default:
                int i3 = this.c;
                TLObject tLObject3 = this.b;
                jwb.C[i3] = false;
                if (tLObject3 instanceof TL_account.TL_themes) {
                    TL_account.TL_themes tL_themes = (TL_account.TL_themes) tLObject3;
                    jwb.E[i3] = tL_themes.hash;
                    jwb.D[i3] = (int) (System.currentTimeMillis() / 1000);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    int size = jwb.F.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        iwb iwbVar2 = (iwb) jwb.F.get(i4);
                        if (iwbVar2.G != null && iwbVar2.F == i3) {
                            arrayList2.add(iwbVar2);
                        } else if (iwbVar2.c0 != null) {
                            for (int i5 = 0; i5 < iwbVar2.c0.size(); i5++) {
                                hwb hwbVar = (hwb) iwbVar2.c0.get(i5);
                                if (hwbVar.r != null && hwbVar.t == i3) {
                                    arrayList2.add(hwbVar);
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
                                HashMap hashMap = jwb.H;
                                iwb iwbVar3 = (iwb) hashMap.get(str3);
                                if (iwbVar3 == null) {
                                    iwbVar3 = new iwb();
                                    iwbVar3.F = i3;
                                    iwbVar3.b = new File(a.h(), str3.concat(".attheme")).getAbsolutePath();
                                    jwb.F.add(iwbVar3);
                                    jwb.G.add(iwbVar3);
                                    z2 = true;
                                } else {
                                    arrayList2.remove(iwbVar3);
                                }
                                iwbVar3.a = tL_theme.title;
                                iwbVar3.G = tL_theme;
                                hashMap.put(iwbVar3.k(), iwbVar3);
                            } else {
                                for (int i7 = 0; i7 < tL_theme.settings.size(); i7++) {
                                    TLRPC.ThemeSettings themeSettings = tL_theme.settings.get(i7);
                                    if (themeSettings != null && (q0 = jwb.q0(themeSettings)) != null && (iwbVar = (iwb) jwb.H.get(q0)) != null && iwbVar.c0 != null) {
                                        hwb hwbVar2 = (hwb) iwbVar.d0.get(tL_theme.id);
                                        if (hwbVar2 != null) {
                                            if (!iwb.a(hwbVar2, themeSettings)) {
                                                iwb.g(hwbVar2, themeSettings);
                                                iwb iwbVar4 = jwb.I;
                                                if (iwbVar4 == iwbVar && iwbVar4.Z == hwbVar2.a) {
                                                    jwb.t1(false, false);
                                                    iwb iwbVar5 = jwb.I;
                                                    jwb.K1(iwbVar5, jwb.J == iwbVar5, -1, null);
                                                }
                                                z2 = true;
                                            }
                                            TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                                            hwbVar2.q = (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null || !wallPaperSettings.motion) ? false : true;
                                            arrayList2.remove(hwbVar2);
                                        } else {
                                            hwbVar2 = iwbVar.d(tL_theme, i3, i7);
                                            TextUtils.isEmpty(hwbVar2.o);
                                        }
                                        hwbVar2.z = tL_theme.isDefault;
                                    }
                                }
                            }
                        }
                    }
                    int size3 = arrayList2.size();
                    for (int i8 = 0; i8 < size3; i8++) {
                        Object obj = arrayList2.get(i8);
                        if (obj instanceof iwb) {
                            iwb iwbVar6 = (iwb) obj;
                            iwbVar6.s();
                            jwb.G.remove(iwbVar6);
                            HashMap hashMap2 = jwb.H;
                            hashMap2.remove(iwbVar6.a);
                            dwb dwbVar = iwbVar6.j0;
                            if (dwbVar != null) {
                                dwbVar.a();
                            }
                            jwb.F.remove(iwbVar6);
                            new File(iwbVar6.b).delete();
                            if (jwb.K == iwbVar6) {
                                jwb.K = jwb.L;
                            } else if (jwb.J == iwbVar6) {
                                jwb.J = (iwb) hashMap2.get("Dark Blue");
                                z = true;
                                if (jwb.I == iwbVar6) {
                                    jwb.t(z ? jwb.J : jwb.K, true, z);
                                }
                            }
                            z = false;
                            if (jwb.I == iwbVar6) {
                            }
                        } else if (obj instanceof hwb) {
                            hwb hwbVar3 = (hwb) obj;
                            if (jwb.j0(hwbVar3.b, hwbVar3, false) && jwb.I == hwbVar3.b) {
                                jwb.t1(false, false);
                                iwb iwbVar7 = jwb.I;
                                jwb.K1(iwbVar7, jwb.J == iwbVar7, -1, null);
                            }
                        }
                    }
                    jwb.y1(true, false);
                    Collections.sort(jwb.F, new ama((byte) 10));
                    if (z2) {
                        ru7.e().k(ru7.t4, new Object[0]);
                    }
                    rx6 d0 = rx6.d0(i3);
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
                        ru7.e().k(ru7.Z4, new Object[0]);
                        break;
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(new lg2(p14.b(i3)));
                        for (int i10 = 0; i10 < arrayList.size(); i10++) {
                            p14 c = p14.c(i3, (TLRPC.TL_theme) arrayList.get(i10));
                            lg2 lg2Var = new lg2(c);
                            if (c.f.size() >= 4) {
                                arrayList4.add(lg2Var);
                            }
                        }
                        yg2.s.b(new ir(d0, arrayList4, i3));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ p66(TLObject tLObject, int i, byte b) {
        this.a = b;
        this.b = tLObject;
        this.c = i;
    }
}
