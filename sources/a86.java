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
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class a86 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ int c;

    public /* synthetic */ a86(int i, TLObject tLObject) {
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
        String p0;
        xle xleVar;
        n4d n4dVar;
        switch (this.a) {
            case 0:
                TLObject tLObject = this.b;
                int i = this.c;
                String str = LaunchActivity.I1;
                if (mob.d(psb.b, tLObject)) {
                    zz6.e0(i).I0(false, true, null);
                    break;
                }
                break;
            case 1:
                TLObject tLObject2 = this.b;
                int i2 = this.c;
                String str2 = LaunchActivity.I1;
                if (mob.d(psb.b, tLObject2)) {
                    zz6.e0(i2).I0(false, true, null);
                    break;
                }
                break;
            default:
                int i3 = this.c;
                TLObject tLObject3 = this.b;
                yle.C[i3] = false;
                if (tLObject3 instanceof h7d) {
                    h7d h7dVar = (h7d) tLObject3;
                    yle.E[i3] = h7dVar.hash;
                    yle.D[i3] = (int) (System.currentTimeMillis() / 1000);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    int size = yle.F.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        xle xleVar2 = (xle) yle.F.get(i4);
                        if (xleVar2.J != null && xleVar2.I == i3) {
                            arrayList2.add(xleVar2);
                        } else if (xleVar2.f0 != null) {
                            for (int i5 = 0; i5 < xleVar2.f0.size(); i5++) {
                                wle wleVar = (wle) xleVar2.f0.get(i5);
                                if (wleVar.r != null && wleVar.t == i3) {
                                    arrayList2.add(wleVar);
                                }
                            }
                        }
                    }
                    int size2 = h7dVar.themes.size();
                    boolean z2 = false;
                    for (int i6 = 0; i6 < size2; i6++) {
                        TLRPC.TL_theme tL_theme = h7dVar.themes.get(i6);
                        if (tL_theme != null) {
                            if (tL_theme.isDefault) {
                                arrayList.add(tL_theme);
                            }
                            ArrayList<avc> arrayList3 = tL_theme.settings;
                            if (arrayList3 == null || arrayList3.size() <= 0) {
                                String str3 = "remote" + tL_theme.id;
                                HashMap hashMap = yle.H;
                                xle xleVar3 = (xle) hashMap.get(str3);
                                if (xleVar3 == null) {
                                    xleVar3 = new xle();
                                    xleVar3.I = i3;
                                    xleVar3.b = new File(a.h(), str3.concat(".attheme")).getAbsolutePath();
                                    yle.F.add(xleVar3);
                                    yle.G.add(xleVar3);
                                    z2 = true;
                                } else {
                                    arrayList2.remove(xleVar3);
                                }
                                xleVar3.a = tL_theme.title;
                                xleVar3.J = tL_theme;
                                hashMap.put(xleVar3.k(), xleVar3);
                            } else {
                                for (int i7 = 0; i7 < tL_theme.settings.size(); i7++) {
                                    avc avcVar = tL_theme.settings.get(i7);
                                    if (avcVar != null && (p0 = yle.p0(avcVar)) != null && (xleVar = (xle) yle.H.get(p0)) != null && xleVar.f0 != null) {
                                        wle wleVar2 = (wle) xleVar.g0.get(tL_theme.id);
                                        if (wleVar2 != null) {
                                            if (!xle.a(wleVar2, avcVar)) {
                                                xle.g(wleVar2, avcVar);
                                                xle xleVar4 = yle.I;
                                                if (xleVar4 == xleVar && xleVar4.c0 == wleVar2.a) {
                                                    yle.s1(false, false);
                                                    xle xleVar5 = yle.I;
                                                    yle.K1(xleVar5, yle.J == xleVar5, -1, null);
                                                }
                                                z2 = true;
                                            }
                                            m4d m4dVar = avcVar.wallpaper;
                                            wleVar2.q = (m4dVar == null || (n4dVar = m4dVar.settings) == null || !n4dVar.motion) ? false : true;
                                            arrayList2.remove(wleVar2);
                                        } else {
                                            wleVar2 = xleVar.d(tL_theme, i3, i7);
                                            TextUtils.isEmpty(wleVar2.o);
                                        }
                                        wleVar2.z = tL_theme.isDefault;
                                    }
                                }
                            }
                        }
                    }
                    int size3 = arrayList2.size();
                    for (int i8 = 0; i8 < size3; i8++) {
                        Object obj = arrayList2.get(i8);
                        if (obj instanceof xle) {
                            xle xleVar6 = (xle) obj;
                            xleVar6.s();
                            yle.G.remove(xleVar6);
                            HashMap hashMap2 = yle.H;
                            hashMap2.remove(xleVar6.a);
                            tle tleVar = xleVar6.m0;
                            if (tleVar != null) {
                                tleVar.a();
                            }
                            yle.F.remove(xleVar6);
                            new File(xleVar6.b).delete();
                            if (yle.K == xleVar6) {
                                yle.K = yle.L;
                            } else if (yle.J == xleVar6) {
                                yle.J = (xle) hashMap2.get("Dark Blue");
                                z = true;
                                if (yle.I == xleVar6) {
                                    yle.q(z ? yle.J : yle.K, true, z);
                                }
                            }
                            z = false;
                            if (yle.I == xleVar6) {
                            }
                        } else if (obj instanceof wle) {
                            wle wleVar3 = (wle) obj;
                            if (yle.i0(wleVar3.b, wleVar3, false) && yle.I == wleVar3.b) {
                                yle.s1(false, false);
                                xle xleVar7 = yle.I;
                                yle.K1(xleVar7, yle.J == xleVar7, -1, null);
                            }
                        }
                    }
                    yle.x1(true, false);
                    Collections.sort(yle.F, new k3a((byte) 20));
                    if (z2) {
                        ex7.e().k(ex7.x4, new Object[0]);
                    }
                    zz6 e0 = zz6.e0(i3);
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
                        e0.E0.clear();
                        ex7.e().k(ex7.d5, new Object[0]);
                        break;
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(new hg2(y24.b(i3)));
                        for (int i10 = 0; i10 < arrayList.size(); i10++) {
                            y24 c = y24.c(i3, (TLRPC.TL_theme) arrayList.get(i10));
                            hg2 hg2Var = new hg2(c);
                            if (c.f.size() >= 4) {
                                arrayList4.add(hg2Var);
                            }
                        }
                        tg2.s.b(new vr(e0, arrayList4, i3));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ a86(TLObject tLObject, int i, byte b) {
        this.a = b;
        this.b = tLObject;
        this.c = i;
    }
}
