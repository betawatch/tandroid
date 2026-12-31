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
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class r46 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ int c;

    public /* synthetic */ r46(int i, TLObject tLObject) {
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
        zue zueVar;
        jbd jbdVar;
        switch (this.a) {
            case 0:
                TLObject tLObject = this.b;
                int i = this.c;
                String str = LaunchActivity.I1;
                if (loa.d(flb.b, tLObject)) {
                    cw6.e0(i).I0(false, true, null);
                    break;
                }
                break;
            case 1:
                TLObject tLObject2 = this.b;
                int i2 = this.c;
                String str2 = LaunchActivity.I1;
                if (loa.d(flb.b, tLObject2)) {
                    cw6.e0(i2).I0(false, true, null);
                    break;
                }
                break;
            default:
                int i3 = this.c;
                TLObject tLObject3 = this.b;
                ave.C[i3] = false;
                if (tLObject3 instanceof jfd) {
                    jfd jfdVar = (jfd) tLObject3;
                    ave.E[i3] = jfdVar.hash;
                    ave.D[i3] = (int) (System.currentTimeMillis() / 1000);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    int size = ave.F.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        zue zueVar2 = (zue) ave.F.get(i4);
                        if (zueVar2.J != null && zueVar2.I == i3) {
                            arrayList2.add(zueVar2);
                        } else if (zueVar2.f0 != null) {
                            for (int i5 = 0; i5 < zueVar2.f0.size(); i5++) {
                                yue yueVar = (yue) zueVar2.f0.get(i5);
                                if (yueVar.r != null && yueVar.t == i3) {
                                    arrayList2.add(yueVar);
                                }
                            }
                        }
                    }
                    int size2 = jfdVar.themes.size();
                    boolean z2 = false;
                    for (int i6 = 0; i6 < size2; i6++) {
                        c1d c1dVar = jfdVar.themes.get(i6);
                        if (c1dVar != null) {
                            if (c1dVar.isDefault) {
                                arrayList.add(c1dVar);
                            }
                            ArrayList<d1d> arrayList3 = c1dVar.settings;
                            if (arrayList3 == null || arrayList3.size() <= 0) {
                                String str3 = "remote" + c1dVar.id;
                                HashMap hashMap = ave.H;
                                zue zueVar3 = (zue) hashMap.get(str3);
                                if (zueVar3 == null) {
                                    zueVar3 = new zue();
                                    zueVar3.I = i3;
                                    zueVar3.b = new File(a.h(), str3.concat(".attheme")).getAbsolutePath();
                                    ave.F.add(zueVar3);
                                    ave.G.add(zueVar3);
                                    z2 = true;
                                } else {
                                    arrayList2.remove(zueVar3);
                                }
                                zueVar3.a = c1dVar.title;
                                zueVar3.J = c1dVar;
                                hashMap.put(zueVar3.k(), zueVar3);
                            } else {
                                for (int i7 = 0; i7 < c1dVar.settings.size(); i7++) {
                                    d1d d1dVar = c1dVar.settings.get(i7);
                                    if (d1dVar != null && (p0 = ave.p0(d1dVar)) != null && (zueVar = (zue) ave.H.get(p0)) != null && zueVar.f0 != null) {
                                        yue yueVar2 = (yue) zueVar.g0.get(c1dVar.id);
                                        if (yueVar2 != null) {
                                            if (!zue.a(yueVar2, d1dVar)) {
                                                zue.g(yueVar2, d1dVar);
                                                zue zueVar4 = ave.I;
                                                if (zueVar4 == zueVar && zueVar4.c0 == yueVar2.a) {
                                                    ave.s1(false, false);
                                                    zue zueVar5 = ave.I;
                                                    ave.K1(zueVar5, ave.J == zueVar5, -1, null);
                                                }
                                                z2 = true;
                                            }
                                            ibd ibdVar = d1dVar.wallpaper;
                                            yueVar2.q = (ibdVar == null || (jbdVar = ibdVar.settings) == null || !jbdVar.motion) ? false : true;
                                            arrayList2.remove(yueVar2);
                                        } else {
                                            yueVar2 = zueVar.d(c1dVar, i3, i7);
                                            TextUtils.isEmpty(yueVar2.o);
                                        }
                                        yueVar2.z = c1dVar.isDefault;
                                    }
                                }
                            }
                        }
                    }
                    int size3 = arrayList2.size();
                    for (int i8 = 0; i8 < size3; i8++) {
                        Object obj = arrayList2.get(i8);
                        if (obj instanceof zue) {
                            zue zueVar6 = (zue) obj;
                            zueVar6.s();
                            ave.G.remove(zueVar6);
                            HashMap hashMap2 = ave.H;
                            hashMap2.remove(zueVar6.a);
                            vue vueVar = zueVar6.m0;
                            if (vueVar != null) {
                                vueVar.a();
                            }
                            ave.F.remove(zueVar6);
                            new File(zueVar6.b).delete();
                            if (ave.K == zueVar6) {
                                ave.K = ave.L;
                            } else if (ave.J == zueVar6) {
                                ave.J = (zue) hashMap2.get("Dark Blue");
                                z = true;
                                if (ave.I == zueVar6) {
                                    ave.q(z ? ave.J : ave.K, true, z);
                                }
                            }
                            z = false;
                            if (ave.I == zueVar6) {
                            }
                        } else if (obj instanceof yue) {
                            yue yueVar3 = (yue) obj;
                            if (ave.i0(yueVar3.b, yueVar3, false) && ave.I == yueVar3.b) {
                                ave.s1(false, false);
                                zue zueVar7 = ave.I;
                                ave.K1(zueVar7, ave.J == zueVar7, -1, null);
                            }
                        }
                    }
                    ave.x1(true, false);
                    Collections.sort(ave.F, new mx9((byte) 20));
                    if (z2) {
                        ws7.e().k(ws7.x4, new Object[0]);
                    }
                    cw6 e0 = cw6.e0(i3);
                    SharedPreferences.Editor edit = a.b.getSharedPreferences("emojithemes_config_" + i3, 0).edit();
                    edit.putInt("count", arrayList.size());
                    for (int i9 = 0; i9 < arrayList.size(); i9++) {
                        c1d c1dVar2 = (c1d) arrayList.get(i9);
                        SerializedData serializedData = new SerializedData(c1dVar2.getObjectSize());
                        c1dVar2.serializeToStream(serializedData);
                        edit.putString("theme_" + i9, Utilities.f(serializedData.toByteArray()));
                    }
                    edit.apply();
                    if (arrayList.isEmpty()) {
                        e0.E0.clear();
                        ws7.e().k(ws7.d5, new Object[0]);
                        break;
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(new ve2(e14.b(i3)));
                        for (int i10 = 0; i10 < arrayList.size(); i10++) {
                            e14 c = e14.c(i3, (c1d) arrayList.get(i10));
                            ve2 ve2Var = new ve2(c);
                            if (c.f.size() >= 4) {
                                arrayList4.add(ve2Var);
                            }
                        }
                        gf2.s.b(new xr(e0, arrayList4, i3));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ r46(TLObject tLObject, int i, byte b) {
        this.a = b;
        this.b = tLObject;
        this.c = i;
    }
}
