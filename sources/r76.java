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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r76 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ int c;

    public /* synthetic */ r76(int i, TLObject tLObject) {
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
        fyb fybVar;
        TLRPC.WallPaperSettings wallPaperSettings;
        switch (this.a) {
            case 0:
                TLObject tLObject = this.b;
                int i = this.c;
                String str = LaunchActivity.D1;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    sy6.d0(i).H0(false, true, null);
                    break;
                }
                break;
            case 1:
                TLObject tLObject2 = this.b;
                int i2 = this.c;
                String str2 = LaunchActivity.D1;
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    sy6.d0(i2).H0(false, true, null);
                    break;
                }
                break;
            default:
                int i3 = this.c;
                TLObject tLObject3 = this.b;
                gyb.C[i3] = false;
                if (tLObject3 instanceof TL_account.TL_themes) {
                    TL_account.TL_themes tL_themes = (TL_account.TL_themes) tLObject3;
                    gyb.E[i3] = tL_themes.hash;
                    gyb.D[i3] = (int) (System.currentTimeMillis() / 1000);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    int size = gyb.F.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        fyb fybVar2 = (fyb) gyb.F.get(i4);
                        if (fybVar2.G != null && fybVar2.F == i3) {
                            arrayList2.add(fybVar2);
                        } else if (fybVar2.c0 != null) {
                            for (int i5 = 0; i5 < fybVar2.c0.size(); i5++) {
                                eyb eybVar = (eyb) fybVar2.c0.get(i5);
                                if (eybVar.r != null && eybVar.t == i3) {
                                    arrayList2.add(eybVar);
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
                                HashMap hashMap = gyb.H;
                                fyb fybVar3 = (fyb) hashMap.get(str3);
                                if (fybVar3 == null) {
                                    fybVar3 = new fyb();
                                    fybVar3.F = i3;
                                    fybVar3.b = new File(a.h(), str3.concat(".attheme")).getAbsolutePath();
                                    gyb.F.add(fybVar3);
                                    gyb.G.add(fybVar3);
                                    z2 = true;
                                } else {
                                    arrayList2.remove(fybVar3);
                                }
                                fybVar3.a = tL_theme.title;
                                fybVar3.G = tL_theme;
                                hashMap.put(fybVar3.k(), fybVar3);
                            } else {
                                for (int i7 = 0; i7 < tL_theme.settings.size(); i7++) {
                                    TLRPC.ThemeSettings themeSettings = tL_theme.settings.get(i7);
                                    if (themeSettings != null && (o0 = gyb.o0(themeSettings)) != null && (fybVar = (fyb) gyb.H.get(o0)) != null && fybVar.c0 != null) {
                                        eyb eybVar2 = (eyb) fybVar.d0.get(tL_theme.id);
                                        if (eybVar2 != null) {
                                            if (!fyb.a(eybVar2, themeSettings)) {
                                                fyb.g(eybVar2, themeSettings);
                                                fyb fybVar4 = gyb.I;
                                                if (fybVar4 == fybVar && fybVar4.Z == eybVar2.a) {
                                                    gyb.r1(false, false);
                                                    fyb fybVar5 = gyb.I;
                                                    gyb.J1(fybVar5, gyb.J == fybVar5, -1, null);
                                                }
                                                z2 = true;
                                            }
                                            TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                                            eybVar2.q = (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null || !wallPaperSettings.motion) ? false : true;
                                            arrayList2.remove(eybVar2);
                                        } else {
                                            eybVar2 = fybVar.d(tL_theme, i3, i7);
                                            TextUtils.isEmpty(eybVar2.o);
                                        }
                                        eybVar2.z = tL_theme.isDefault;
                                    }
                                }
                            }
                        }
                    }
                    int size3 = arrayList2.size();
                    for (int i8 = 0; i8 < size3; i8++) {
                        Object obj = arrayList2.get(i8);
                        if (obj instanceof fyb) {
                            fyb fybVar6 = (fyb) obj;
                            fybVar6.s();
                            gyb.G.remove(fybVar6);
                            HashMap hashMap2 = gyb.H;
                            hashMap2.remove(fybVar6.a);
                            byb bybVar = fybVar6.j0;
                            if (bybVar != null) {
                                bybVar.a();
                            }
                            gyb.F.remove(fybVar6);
                            new File(fybVar6.b).delete();
                            if (gyb.K == fybVar6) {
                                gyb.K = gyb.L;
                            } else if (gyb.J == fybVar6) {
                                gyb.J = (fyb) hashMap2.get("Dark Blue");
                                z = true;
                                if (gyb.I == fybVar6) {
                                    gyb.q(z ? gyb.J : gyb.K, true, z);
                                }
                            }
                            z = false;
                            if (gyb.I == fybVar6) {
                            }
                        } else if (obj instanceof eyb) {
                            eyb eybVar3 = (eyb) obj;
                            if (gyb.h0(eybVar3.b, eybVar3, false) && gyb.I == eybVar3.b) {
                                gyb.r1(false, false);
                                fyb fybVar7 = gyb.I;
                                gyb.J1(fybVar7, gyb.J == fybVar7, -1, null);
                            }
                        }
                    }
                    gyb.w1(true, false);
                    Collections.sort(gyb.F, new qna((byte) 10));
                    if (z2) {
                        uv7.e().k(uv7.t4, new Object[0]);
                    }
                    sy6 d0 = sy6.d0(i3);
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
                        uv7.e().k(uv7.Z4, new Object[0]);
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

    public /* synthetic */ r76(TLObject tLObject, int i, byte b) {
        this.a = b;
        this.b = tLObject;
        this.c = i;
    }
}
