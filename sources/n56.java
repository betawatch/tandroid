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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class n56 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ int c;

    public /* synthetic */ n56(int i, TLObject tLObject) {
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
        rvb rvbVar;
        TLRPC.WallPaperSettings wallPaperSettings;
        switch (this.a) {
            case 0:
                TLObject tLObject = this.b;
                int i = this.c;
                String str = LaunchActivity.C1;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    yw6.d0(i).H0(false, true, null);
                    break;
                }
                break;
            case 1:
                TLObject tLObject2 = this.b;
                int i2 = this.c;
                String str2 = LaunchActivity.C1;
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    yw6.d0(i2).H0(false, true, null);
                    break;
                }
                break;
            default:
                int i3 = this.c;
                TLObject tLObject3 = this.b;
                svb.C[i3] = false;
                if (tLObject3 instanceof TL_account.TL_themes) {
                    TL_account.TL_themes tL_themes = (TL_account.TL_themes) tLObject3;
                    svb.E[i3] = tL_themes.hash;
                    svb.D[i3] = (int) (System.currentTimeMillis() / 1000);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    int size = svb.F.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        rvb rvbVar2 = (rvb) svb.F.get(i4);
                        if (rvbVar2.G != null && rvbVar2.F == i3) {
                            arrayList2.add(rvbVar2);
                        } else if (rvbVar2.c0 != null) {
                            for (int i5 = 0; i5 < rvbVar2.c0.size(); i5++) {
                                qvb qvbVar = (qvb) rvbVar2.c0.get(i5);
                                if (qvbVar.r != null && qvbVar.t == i3) {
                                    arrayList2.add(qvbVar);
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
                                HashMap hashMap = svb.H;
                                rvb rvbVar3 = (rvb) hashMap.get(str3);
                                if (rvbVar3 == null) {
                                    rvbVar3 = new rvb();
                                    rvbVar3.F = i3;
                                    rvbVar3.b = new File(a.h(), str3.concat(".attheme")).getAbsolutePath();
                                    svb.F.add(rvbVar3);
                                    svb.G.add(rvbVar3);
                                    z2 = true;
                                } else {
                                    arrayList2.remove(rvbVar3);
                                }
                                rvbVar3.a = tL_theme.title;
                                rvbVar3.G = tL_theme;
                                hashMap.put(rvbVar3.k(), rvbVar3);
                            } else {
                                for (int i7 = 0; i7 < tL_theme.settings.size(); i7++) {
                                    TLRPC.ThemeSettings themeSettings = tL_theme.settings.get(i7);
                                    if (themeSettings != null && (q0 = svb.q0(themeSettings)) != null && (rvbVar = (rvb) svb.H.get(q0)) != null && rvbVar.c0 != null) {
                                        qvb qvbVar2 = (qvb) rvbVar.d0.get(tL_theme.id);
                                        if (qvbVar2 != null) {
                                            if (!rvb.a(qvbVar2, themeSettings)) {
                                                rvb.g(qvbVar2, themeSettings);
                                                rvb rvbVar4 = svb.I;
                                                if (rvbVar4 == rvbVar && rvbVar4.Z == qvbVar2.a) {
                                                    svb.t1(false, false);
                                                    rvb rvbVar5 = svb.I;
                                                    svb.K1(rvbVar5, svb.J == rvbVar5, -1, null);
                                                }
                                                z2 = true;
                                            }
                                            TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                                            qvbVar2.q = (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null || !wallPaperSettings.motion) ? false : true;
                                            arrayList2.remove(qvbVar2);
                                        } else {
                                            qvbVar2 = rvbVar.d(tL_theme, i3, i7);
                                            TextUtils.isEmpty(qvbVar2.o);
                                        }
                                        qvbVar2.z = tL_theme.isDefault;
                                    }
                                }
                            }
                        }
                    }
                    int size3 = arrayList2.size();
                    for (int i8 = 0; i8 < size3; i8++) {
                        Object obj = arrayList2.get(i8);
                        if (obj instanceof rvb) {
                            rvb rvbVar6 = (rvb) obj;
                            rvbVar6.s();
                            svb.G.remove(rvbVar6);
                            HashMap hashMap2 = svb.H;
                            hashMap2.remove(rvbVar6.a);
                            mvb mvbVar = rvbVar6.j0;
                            if (mvbVar != null) {
                                mvbVar.a();
                            }
                            svb.F.remove(rvbVar6);
                            new File(rvbVar6.b).delete();
                            if (svb.K == rvbVar6) {
                                svb.K = svb.L;
                            } else if (svb.J == rvbVar6) {
                                svb.J = (rvb) hashMap2.get("Dark Blue");
                                z = true;
                                if (svb.I == rvbVar6) {
                                    svb.t(z ? svb.J : svb.K, true, z);
                                }
                            }
                            z = false;
                            if (svb.I == rvbVar6) {
                            }
                        } else if (obj instanceof qvb) {
                            qvb qvbVar3 = (qvb) obj;
                            if (svb.j0(qvbVar3.b, qvbVar3, false) && svb.I == qvbVar3.b) {
                                svb.t1(false, false);
                                rvb rvbVar7 = svb.I;
                                svb.K1(rvbVar7, svb.J == rvbVar7, -1, null);
                            }
                        }
                    }
                    svb.y1(true, false);
                    Collections.sort(svb.F, new ena((byte) 8));
                    if (z2) {
                        yt7.e().k(yt7.t4, new Object[0]);
                    }
                    yw6 d0 = yw6.d0(i3);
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
                        yt7.e().k(yt7.Z4, new Object[0]);
                        break;
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(new ig2(m14.b(i3)));
                        for (int i10 = 0; i10 < arrayList.size(); i10++) {
                            m14 c = m14.c(i3, (TLRPC.TL_theme) arrayList.get(i10));
                            ig2 ig2Var = new ig2(c);
                            if (c.f.size() >= 4) {
                                arrayList4.add(ig2Var);
                            }
                        }
                        vg2.s.b(new br(d0, arrayList4, i3));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ n56(TLObject tLObject, int i, byte b) {
        this.a = b;
        this.b = tLObject;
        this.c = i;
    }
}
