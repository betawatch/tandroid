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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i56 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ int c;

    public /* synthetic */ i56(int i, TLObject tLObject) {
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
        kvb kvbVar;
        TLRPC.WallPaperSettings wallPaperSettings;
        switch (this.a) {
            case 0:
                TLObject tLObject = this.b;
                int i = this.c;
                String str = LaunchActivity.C1;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    sw6.d0(i).H0(false, true, null);
                    break;
                }
                break;
            case 1:
                TLObject tLObject2 = this.b;
                int i2 = this.c;
                String str2 = LaunchActivity.C1;
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    sw6.d0(i2).H0(false, true, null);
                    break;
                }
                break;
            default:
                int i3 = this.c;
                TLObject tLObject3 = this.b;
                lvb.C[i3] = false;
                if (tLObject3 instanceof TL_account.TL_themes) {
                    TL_account.TL_themes tL_themes = (TL_account.TL_themes) tLObject3;
                    lvb.E[i3] = tL_themes.hash;
                    lvb.D[i3] = (int) (System.currentTimeMillis() / 1000);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    int size = lvb.F.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        kvb kvbVar2 = (kvb) lvb.F.get(i4);
                        if (kvbVar2.G != null && kvbVar2.F == i3) {
                            arrayList2.add(kvbVar2);
                        } else if (kvbVar2.c0 != null) {
                            for (int i5 = 0; i5 < kvbVar2.c0.size(); i5++) {
                                jvb jvbVar = (jvb) kvbVar2.c0.get(i5);
                                if (jvbVar.r != null && jvbVar.t == i3) {
                                    arrayList2.add(jvbVar);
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
                                HashMap hashMap = lvb.H;
                                kvb kvbVar3 = (kvb) hashMap.get(str3);
                                if (kvbVar3 == null) {
                                    kvbVar3 = new kvb();
                                    kvbVar3.F = i3;
                                    kvbVar3.b = new File(a.h(), str3.concat(".attheme")).getAbsolutePath();
                                    lvb.F.add(kvbVar3);
                                    lvb.G.add(kvbVar3);
                                    z2 = true;
                                } else {
                                    arrayList2.remove(kvbVar3);
                                }
                                kvbVar3.a = tL_theme.title;
                                kvbVar3.G = tL_theme;
                                hashMap.put(kvbVar3.k(), kvbVar3);
                            } else {
                                for (int i7 = 0; i7 < tL_theme.settings.size(); i7++) {
                                    TLRPC.ThemeSettings themeSettings = tL_theme.settings.get(i7);
                                    if (themeSettings != null && (q0 = lvb.q0(themeSettings)) != null && (kvbVar = (kvb) lvb.H.get(q0)) != null && kvbVar.c0 != null) {
                                        jvb jvbVar2 = (jvb) kvbVar.d0.get(tL_theme.id);
                                        if (jvbVar2 != null) {
                                            if (!kvb.a(jvbVar2, themeSettings)) {
                                                kvb.g(jvbVar2, themeSettings);
                                                kvb kvbVar4 = lvb.I;
                                                if (kvbVar4 == kvbVar && kvbVar4.Z == jvbVar2.a) {
                                                    lvb.r1(false, false);
                                                    kvb kvbVar5 = lvb.I;
                                                    lvb.I1(kvbVar5, lvb.J == kvbVar5, -1, null);
                                                }
                                                z2 = true;
                                            }
                                            TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                                            jvbVar2.q = (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null || !wallPaperSettings.motion) ? false : true;
                                            arrayList2.remove(jvbVar2);
                                        } else {
                                            jvbVar2 = kvbVar.d(tL_theme, i3, i7);
                                            TextUtils.isEmpty(jvbVar2.o);
                                        }
                                        jvbVar2.z = tL_theme.isDefault;
                                    }
                                }
                            }
                        }
                    }
                    int size3 = arrayList2.size();
                    for (int i8 = 0; i8 < size3; i8++) {
                        Object obj = arrayList2.get(i8);
                        if (obj instanceof kvb) {
                            kvb kvbVar6 = (kvb) obj;
                            kvbVar6.s();
                            lvb.G.remove(kvbVar6);
                            HashMap hashMap2 = lvb.H;
                            hashMap2.remove(kvbVar6.a);
                            gvb gvbVar = kvbVar6.j0;
                            if (gvbVar != null) {
                                gvbVar.a();
                            }
                            lvb.F.remove(kvbVar6);
                            new File(kvbVar6.b).delete();
                            if (lvb.K == kvbVar6) {
                                lvb.K = lvb.L;
                            } else if (lvb.J == kvbVar6) {
                                lvb.J = (kvb) hashMap2.get("Dark Blue");
                                z = true;
                                if (lvb.I == kvbVar6) {
                                    lvb.t(z ? lvb.J : lvb.K, true, z);
                                }
                            }
                            z = false;
                            if (lvb.I == kvbVar6) {
                            }
                        } else if (obj instanceof jvb) {
                            jvb jvbVar3 = (jvb) obj;
                            if (lvb.j0(jvbVar3.b, jvbVar3, false) && lvb.I == jvbVar3.b) {
                                lvb.r1(false, false);
                                kvb kvbVar7 = lvb.I;
                                lvb.I1(kvbVar7, lvb.J == kvbVar7, -1, null);
                            }
                        }
                    }
                    lvb.w1(true, false);
                    Collections.sort(lvb.F, new kua((byte) 7));
                    if (z2) {
                        rt7.e().k(rt7.t4, new Object[0]);
                    }
                    sw6 d0 = sw6.d0(i3);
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
                        rt7.e().k(rt7.Z4, new Object[0]);
                        break;
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(new dg2(i14.b(i3)));
                        for (int i10 = 0; i10 < arrayList.size(); i10++) {
                            i14 c = i14.c(i3, (TLRPC.TL_theme) arrayList.get(i10));
                            dg2 dg2Var = new dg2(c);
                            if (c.f.size() >= 4) {
                                arrayList4.add(dg2Var);
                            }
                        }
                        qg2.s.b(new wq(d0, arrayList4, i3));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ i56(TLObject tLObject, int i, byte b) {
        this.a = b;
        this.b = tLObject;
        this.c = i;
    }
}
