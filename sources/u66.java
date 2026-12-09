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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u66 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ int c;

    public /* synthetic */ u66(int i, TLObject tLObject) {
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
        mwb mwbVar;
        TLRPC.WallPaperSettings wallPaperSettings;
        switch (this.a) {
            case 0:
                TLObject tLObject = this.b;
                int i = this.c;
                String str = LaunchActivity.C1;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    dy6.d0(i).H0(false, true, null);
                    break;
                }
                break;
            case 1:
                TLObject tLObject2 = this.b;
                int i2 = this.c;
                String str2 = LaunchActivity.C1;
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    dy6.d0(i2).H0(false, true, null);
                    break;
                }
                break;
            default:
                int i3 = this.c;
                TLObject tLObject3 = this.b;
                nwb.C[i3] = false;
                if (tLObject3 instanceof TL_account.TL_themes) {
                    TL_account.TL_themes tL_themes = (TL_account.TL_themes) tLObject3;
                    nwb.E[i3] = tL_themes.hash;
                    nwb.D[i3] = (int) (System.currentTimeMillis() / 1000);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    int size = nwb.F.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        mwb mwbVar2 = (mwb) nwb.F.get(i4);
                        if (mwbVar2.G != null && mwbVar2.F == i3) {
                            arrayList2.add(mwbVar2);
                        } else if (mwbVar2.c0 != null) {
                            for (int i5 = 0; i5 < mwbVar2.c0.size(); i5++) {
                                lwb lwbVar = (lwb) mwbVar2.c0.get(i5);
                                if (lwbVar.r != null && lwbVar.t == i3) {
                                    arrayList2.add(lwbVar);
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
                                HashMap hashMap = nwb.H;
                                mwb mwbVar3 = (mwb) hashMap.get(str3);
                                if (mwbVar3 == null) {
                                    mwbVar3 = new mwb();
                                    mwbVar3.F = i3;
                                    mwbVar3.b = new File(a.h(), str3.concat(".attheme")).getAbsolutePath();
                                    nwb.F.add(mwbVar3);
                                    nwb.G.add(mwbVar3);
                                    z2 = true;
                                } else {
                                    arrayList2.remove(mwbVar3);
                                }
                                mwbVar3.a = tL_theme.title;
                                mwbVar3.G = tL_theme;
                                hashMap.put(mwbVar3.k(), mwbVar3);
                            } else {
                                for (int i7 = 0; i7 < tL_theme.settings.size(); i7++) {
                                    TLRPC.ThemeSettings themeSettings = tL_theme.settings.get(i7);
                                    if (themeSettings != null && (q0 = nwb.q0(themeSettings)) != null && (mwbVar = (mwb) nwb.H.get(q0)) != null && mwbVar.c0 != null) {
                                        lwb lwbVar2 = (lwb) mwbVar.d0.get(tL_theme.id);
                                        if (lwbVar2 != null) {
                                            if (!mwb.a(lwbVar2, themeSettings)) {
                                                mwb.g(lwbVar2, themeSettings);
                                                mwb mwbVar4 = nwb.I;
                                                if (mwbVar4 == mwbVar && mwbVar4.Z == lwbVar2.a) {
                                                    nwb.t1(false, false);
                                                    mwb mwbVar5 = nwb.I;
                                                    nwb.K1(mwbVar5, nwb.J == mwbVar5, -1, null);
                                                }
                                                z2 = true;
                                            }
                                            TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                                            lwbVar2.q = (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null || !wallPaperSettings.motion) ? false : true;
                                            arrayList2.remove(lwbVar2);
                                        } else {
                                            lwbVar2 = mwbVar.d(tL_theme, i3, i7);
                                            TextUtils.isEmpty(lwbVar2.o);
                                        }
                                        lwbVar2.z = tL_theme.isDefault;
                                    }
                                }
                            }
                        }
                    }
                    int size3 = arrayList2.size();
                    for (int i8 = 0; i8 < size3; i8++) {
                        Object obj = arrayList2.get(i8);
                        if (obj instanceof mwb) {
                            mwb mwbVar6 = (mwb) obj;
                            mwbVar6.s();
                            nwb.G.remove(mwbVar6);
                            HashMap hashMap2 = nwb.H;
                            hashMap2.remove(mwbVar6.a);
                            hwb hwbVar = mwbVar6.j0;
                            if (hwbVar != null) {
                                hwbVar.a();
                            }
                            nwb.F.remove(mwbVar6);
                            new File(mwbVar6.b).delete();
                            if (nwb.K == mwbVar6) {
                                nwb.K = nwb.L;
                            } else if (nwb.J == mwbVar6) {
                                nwb.J = (mwb) hashMap2.get("Dark Blue");
                                z = true;
                                if (nwb.I == mwbVar6) {
                                    nwb.t(z ? nwb.J : nwb.K, true, z);
                                }
                            }
                            z = false;
                            if (nwb.I == mwbVar6) {
                            }
                        } else if (obj instanceof lwb) {
                            lwb lwbVar3 = (lwb) obj;
                            if (nwb.j0(lwbVar3.b, lwbVar3, false) && nwb.I == lwbVar3.b) {
                                nwb.t1(false, false);
                                mwb mwbVar7 = nwb.I;
                                nwb.K1(mwbVar7, nwb.J == mwbVar7, -1, null);
                            }
                        }
                    }
                    nwb.y1(true, false);
                    Collections.sort(nwb.F, new hma((byte) 10));
                    if (z2) {
                        dv7.e().k(dv7.t4, new Object[0]);
                    }
                    dy6 d0 = dy6.d0(i3);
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
                        dv7.e().k(dv7.Z4, new Object[0]);
                        break;
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(new mg2(r14.b(i3)));
                        for (int i10 = 0; i10 < arrayList.size(); i10++) {
                            r14 c = r14.c(i3, (TLRPC.TL_theme) arrayList.get(i10));
                            mg2 mg2Var = new mg2(c);
                            if (c.f.size() >= 4) {
                                arrayList4.add(mg2Var);
                            }
                        }
                        zg2.s.b(new ir(d0, arrayList4, i3));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ u66(TLObject tLObject, int i, byte b) {
        this.a = b;
        this.b = tLObject;
        this.c = i;
    }
}
