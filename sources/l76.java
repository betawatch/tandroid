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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l76 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ int c;

    public /* synthetic */ l76(int i, TLObject tLObject) {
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
        uxb uxbVar;
        TLRPC.WallPaperSettings wallPaperSettings;
        switch (this.a) {
            case 0:
                TLObject tLObject = this.b;
                int i = this.c;
                String str = LaunchActivity.D1;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    my6.d0(i).H0(false, true, null);
                    break;
                }
                break;
            case 1:
                TLObject tLObject2 = this.b;
                int i2 = this.c;
                String str2 = LaunchActivity.D1;
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    my6.d0(i2).H0(false, true, null);
                    break;
                }
                break;
            default:
                int i3 = this.c;
                TLObject tLObject3 = this.b;
                vxb.C[i3] = false;
                if (tLObject3 instanceof TL_account.TL_themes) {
                    TL_account.TL_themes tL_themes = (TL_account.TL_themes) tLObject3;
                    vxb.E[i3] = tL_themes.hash;
                    vxb.D[i3] = (int) (System.currentTimeMillis() / 1000);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    int size = vxb.F.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        uxb uxbVar2 = (uxb) vxb.F.get(i4);
                        if (uxbVar2.G != null && uxbVar2.F == i3) {
                            arrayList2.add(uxbVar2);
                        } else if (uxbVar2.c0 != null) {
                            for (int i5 = 0; i5 < uxbVar2.c0.size(); i5++) {
                                txb txbVar = (txb) uxbVar2.c0.get(i5);
                                if (txbVar.r != null && txbVar.t == i3) {
                                    arrayList2.add(txbVar);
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
                                HashMap hashMap = vxb.H;
                                uxb uxbVar3 = (uxb) hashMap.get(str3);
                                if (uxbVar3 == null) {
                                    uxbVar3 = new uxb();
                                    uxbVar3.F = i3;
                                    uxbVar3.b = new File(a.h(), str3.concat(".attheme")).getAbsolutePath();
                                    vxb.F.add(uxbVar3);
                                    vxb.G.add(uxbVar3);
                                    z2 = true;
                                } else {
                                    arrayList2.remove(uxbVar3);
                                }
                                uxbVar3.a = tL_theme.title;
                                uxbVar3.G = tL_theme;
                                hashMap.put(uxbVar3.k(), uxbVar3);
                            } else {
                                for (int i7 = 0; i7 < tL_theme.settings.size(); i7++) {
                                    TLRPC.ThemeSettings themeSettings = tL_theme.settings.get(i7);
                                    if (themeSettings != null && (o0 = vxb.o0(themeSettings)) != null && (uxbVar = (uxb) vxb.H.get(o0)) != null && uxbVar.c0 != null) {
                                        txb txbVar2 = (txb) uxbVar.d0.get(tL_theme.id);
                                        if (txbVar2 != null) {
                                            if (!uxb.a(txbVar2, themeSettings)) {
                                                uxb.g(txbVar2, themeSettings);
                                                uxb uxbVar4 = vxb.I;
                                                if (uxbVar4 == uxbVar && uxbVar4.Z == txbVar2.a) {
                                                    vxb.r1(false, false);
                                                    uxb uxbVar5 = vxb.I;
                                                    vxb.J1(uxbVar5, vxb.J == uxbVar5, -1, null);
                                                }
                                                z2 = true;
                                            }
                                            TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                                            txbVar2.q = (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null || !wallPaperSettings.motion) ? false : true;
                                            arrayList2.remove(txbVar2);
                                        } else {
                                            txbVar2 = uxbVar.d(tL_theme, i3, i7);
                                            TextUtils.isEmpty(txbVar2.o);
                                        }
                                        txbVar2.z = tL_theme.isDefault;
                                    }
                                }
                            }
                        }
                    }
                    int size3 = arrayList2.size();
                    for (int i8 = 0; i8 < size3; i8++) {
                        Object obj = arrayList2.get(i8);
                        if (obj instanceof uxb) {
                            uxb uxbVar6 = (uxb) obj;
                            uxbVar6.s();
                            vxb.G.remove(uxbVar6);
                            HashMap hashMap2 = vxb.H;
                            hashMap2.remove(uxbVar6.a);
                            qxb qxbVar = uxbVar6.j0;
                            if (qxbVar != null) {
                                qxbVar.a();
                            }
                            vxb.F.remove(uxbVar6);
                            new File(uxbVar6.b).delete();
                            if (vxb.K == uxbVar6) {
                                vxb.K = vxb.L;
                            } else if (vxb.J == uxbVar6) {
                                vxb.J = (uxb) hashMap2.get("Dark Blue");
                                z = true;
                                if (vxb.I == uxbVar6) {
                                    vxb.q(z ? vxb.J : vxb.K, true, z);
                                }
                            }
                            z = false;
                            if (vxb.I == uxbVar6) {
                            }
                        } else if (obj instanceof txb) {
                            txb txbVar3 = (txb) obj;
                            if (vxb.h0(txbVar3.b, txbVar3, false) && vxb.I == txbVar3.b) {
                                vxb.r1(false, false);
                                uxb uxbVar7 = vxb.I;
                                vxb.J1(uxbVar7, vxb.J == uxbVar7, -1, null);
                            }
                        }
                    }
                    vxb.w1(true, false);
                    Collections.sort(vxb.F, new kna((byte) 10));
                    if (z2) {
                        ov7.e().k(ov7.t4, new Object[0]);
                    }
                    my6 d0 = my6.d0(i3);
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
                        ov7.e().k(ov7.Z4, new Object[0]);
                        break;
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(new ug2(c24.b(i3)));
                        for (int i10 = 0; i10 < arrayList.size(); i10++) {
                            c24 c = c24.c(i3, (TLRPC.TL_theme) arrayList.get(i10));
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

    public /* synthetic */ l76(TLObject tLObject, int i, byte b) {
        this.a = b;
        this.b = tLObject;
        this.c = i;
    }
}
