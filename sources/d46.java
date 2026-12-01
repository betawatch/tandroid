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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d46 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ int c;

    public /* synthetic */ d46(int i, TLObject tLObject) {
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
        dtb dtbVar;
        TLRPC.WallPaperSettings wallPaperSettings;
        switch (this.a) {
            case 0:
                TLObject tLObject = this.b;
                int i = this.c;
                String str = LaunchActivity.C1;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    nv6.d0(i).H0(false, true, null);
                    break;
                }
                break;
            case 1:
                TLObject tLObject2 = this.b;
                int i2 = this.c;
                String str2 = LaunchActivity.C1;
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    nv6.d0(i2).H0(false, true, null);
                    break;
                }
                break;
            default:
                int i3 = this.c;
                TLObject tLObject3 = this.b;
                etb.C[i3] = false;
                if (tLObject3 instanceof TL_account.TL_themes) {
                    TL_account.TL_themes tL_themes = (TL_account.TL_themes) tLObject3;
                    etb.E[i3] = tL_themes.hash;
                    etb.D[i3] = (int) (System.currentTimeMillis() / 1000);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    int size = etb.F.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        dtb dtbVar2 = (dtb) etb.F.get(i4);
                        if (dtbVar2.G != null && dtbVar2.F == i3) {
                            arrayList2.add(dtbVar2);
                        } else if (dtbVar2.c0 != null) {
                            for (int i5 = 0; i5 < dtbVar2.c0.size(); i5++) {
                                ctb ctbVar = (ctb) dtbVar2.c0.get(i5);
                                if (ctbVar.r != null && ctbVar.t == i3) {
                                    arrayList2.add(ctbVar);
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
                                HashMap hashMap = etb.H;
                                dtb dtbVar3 = (dtb) hashMap.get(str3);
                                if (dtbVar3 == null) {
                                    dtbVar3 = new dtb();
                                    dtbVar3.F = i3;
                                    dtbVar3.b = new File(a.h(), str3.concat(".attheme")).getAbsolutePath();
                                    etb.F.add(dtbVar3);
                                    etb.G.add(dtbVar3);
                                    z2 = true;
                                } else {
                                    arrayList2.remove(dtbVar3);
                                }
                                dtbVar3.a = tL_theme.title;
                                dtbVar3.G = tL_theme;
                                hashMap.put(dtbVar3.k(), dtbVar3);
                            } else {
                                for (int i7 = 0; i7 < tL_theme.settings.size(); i7++) {
                                    TLRPC.ThemeSettings themeSettings = tL_theme.settings.get(i7);
                                    if (themeSettings != null && (q0 = etb.q0(themeSettings)) != null && (dtbVar = (dtb) etb.H.get(q0)) != null && dtbVar.c0 != null) {
                                        ctb ctbVar2 = (ctb) dtbVar.d0.get(tL_theme.id);
                                        if (ctbVar2 != null) {
                                            if (!dtb.a(ctbVar2, themeSettings)) {
                                                dtb.g(ctbVar2, themeSettings);
                                                dtb dtbVar4 = etb.I;
                                                if (dtbVar4 == dtbVar && dtbVar4.Z == ctbVar2.a) {
                                                    etb.r1(false, false);
                                                    dtb dtbVar5 = etb.I;
                                                    etb.I1(dtbVar5, etb.J == dtbVar5, -1, null);
                                                }
                                                z2 = true;
                                            }
                                            TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                                            ctbVar2.q = (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null || !wallPaperSettings.motion) ? false : true;
                                            arrayList2.remove(ctbVar2);
                                        } else {
                                            ctbVar2 = dtbVar.d(tL_theme, i3, i7);
                                            TextUtils.isEmpty(ctbVar2.o);
                                        }
                                        ctbVar2.z = tL_theme.isDefault;
                                    }
                                }
                            }
                        }
                    }
                    int size3 = arrayList2.size();
                    for (int i8 = 0; i8 < size3; i8++) {
                        Object obj = arrayList2.get(i8);
                        if (obj instanceof dtb) {
                            dtb dtbVar6 = (dtb) obj;
                            dtbVar6.s();
                            etb.G.remove(dtbVar6);
                            HashMap hashMap2 = etb.H;
                            hashMap2.remove(dtbVar6.a);
                            zsb zsbVar = dtbVar6.j0;
                            if (zsbVar != null) {
                                zsbVar.a();
                            }
                            etb.F.remove(dtbVar6);
                            new File(dtbVar6.b).delete();
                            if (etb.K == dtbVar6) {
                                etb.K = etb.L;
                            } else if (etb.J == dtbVar6) {
                                etb.J = (dtb) hashMap2.get("Dark Blue");
                                z = true;
                                if (etb.I == dtbVar6) {
                                    etb.t(z ? etb.J : etb.K, true, z);
                                }
                            }
                            z = false;
                            if (etb.I == dtbVar6) {
                            }
                        } else if (obj instanceof ctb) {
                            ctb ctbVar3 = (ctb) obj;
                            if (etb.j0(ctbVar3.b, ctbVar3, false) && etb.I == ctbVar3.b) {
                                etb.r1(false, false);
                                dtb dtbVar7 = etb.I;
                                etb.I1(dtbVar7, etb.J == dtbVar7, -1, null);
                            }
                        }
                    }
                    etb.w1(true, false);
                    Collections.sort(etb.F, new fsa((byte) 7));
                    if (z2) {
                        or7.e().k(or7.r4, new Object[0]);
                    }
                    nv6 d0 = nv6.d0(i3);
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
                        or7.e().k(or7.X4, new Object[0]);
                        break;
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(new qf2(m04.b(i3)));
                        for (int i10 = 0; i10 < arrayList.size(); i10++) {
                            m04 c = m04.c(i3, (TLRPC.TL_theme) arrayList.get(i10));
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

    public /* synthetic */ d46(TLObject tLObject, int i, byte b) {
        this.a = b;
        this.b = tLObject;
        this.c = i;
    }
}
