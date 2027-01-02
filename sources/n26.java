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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class n26 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ int c;

    public /* synthetic */ n26(int i, TLObject tLObject) {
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
        dve dveVar;
        nbd nbdVar;
        switch (this.a) {
            case 0:
                TLObject tLObject = this.b;
                int i = this.c;
                String str = LaunchActivity.I1;
                if (dja.b(xfb.b, tLObject)) {
                    ut6.e0(i).I0(false, true, null);
                    break;
                }
                break;
            case 1:
                TLObject tLObject2 = this.b;
                int i2 = this.c;
                String str2 = LaunchActivity.I1;
                if (dja.b(xfb.b, tLObject2)) {
                    ut6.e0(i2).I0(false, true, null);
                    break;
                }
                break;
            default:
                int i3 = this.c;
                TLObject tLObject3 = this.b;
                eve.C[i3] = false;
                if (tLObject3 instanceof mfd) {
                    mfd mfdVar = (mfd) tLObject3;
                    eve.E[i3] = mfdVar.hash;
                    eve.D[i3] = (int) (System.currentTimeMillis() / 1000);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    int size = eve.F.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        dve dveVar2 = (dve) eve.F.get(i4);
                        if (dveVar2.J != null && dveVar2.I == i3) {
                            arrayList2.add(dveVar2);
                        } else if (dveVar2.f0 != null) {
                            for (int i5 = 0; i5 < dveVar2.f0.size(); i5++) {
                                cve cveVar = (cve) dveVar2.f0.get(i5);
                                if (cveVar.r != null && cveVar.t == i3) {
                                    arrayList2.add(cveVar);
                                }
                            }
                        }
                    }
                    int size2 = mfdVar.themes.size();
                    boolean z2 = false;
                    for (int i6 = 0; i6 < size2; i6++) {
                        i1d i1dVar = mfdVar.themes.get(i6);
                        if (i1dVar != null) {
                            if (i1dVar.isDefault) {
                                arrayList.add(i1dVar);
                            }
                            ArrayList<j1d> arrayList3 = i1dVar.settings;
                            if (arrayList3 == null || arrayList3.size() <= 0) {
                                String str3 = "remote" + i1dVar.id;
                                HashMap hashMap = eve.H;
                                dve dveVar3 = (dve) hashMap.get(str3);
                                if (dveVar3 == null) {
                                    dveVar3 = new dve();
                                    dveVar3.I = i3;
                                    dveVar3.b = new File(a.h(), str3.concat(".attheme")).getAbsolutePath();
                                    eve.F.add(dveVar3);
                                    eve.G.add(dveVar3);
                                    z2 = true;
                                } else {
                                    arrayList2.remove(dveVar3);
                                }
                                dveVar3.a = i1dVar.title;
                                dveVar3.J = i1dVar;
                                hashMap.put(dveVar3.k(), dveVar3);
                            } else {
                                for (int i7 = 0; i7 < i1dVar.settings.size(); i7++) {
                                    j1d j1dVar = i1dVar.settings.get(i7);
                                    if (j1dVar != null && (p0 = eve.p0(j1dVar)) != null && (dveVar = (dve) eve.H.get(p0)) != null && dveVar.f0 != null) {
                                        cve cveVar2 = (cve) dveVar.g0.get(i1dVar.id);
                                        if (cveVar2 != null) {
                                            if (!dve.a(cveVar2, j1dVar)) {
                                                dve.g(cveVar2, j1dVar);
                                                dve dveVar4 = eve.I;
                                                if (dveVar4 == dveVar && dveVar4.c0 == cveVar2.a) {
                                                    eve.s1(false, false);
                                                    dve dveVar5 = eve.I;
                                                    eve.K1(dveVar5, eve.J == dveVar5, -1, null);
                                                }
                                                z2 = true;
                                            }
                                            mbd mbdVar = j1dVar.wallpaper;
                                            cveVar2.q = (mbdVar == null || (nbdVar = mbdVar.settings) == null || !nbdVar.motion) ? false : true;
                                            arrayList2.remove(cveVar2);
                                        } else {
                                            cveVar2 = dveVar.d(i1dVar, i3, i7);
                                            TextUtils.isEmpty(cveVar2.o);
                                        }
                                        cveVar2.z = i1dVar.isDefault;
                                    }
                                }
                            }
                        }
                    }
                    int size3 = arrayList2.size();
                    for (int i8 = 0; i8 < size3; i8++) {
                        Object obj = arrayList2.get(i8);
                        if (obj instanceof dve) {
                            dve dveVar6 = (dve) obj;
                            dveVar6.s();
                            eve.G.remove(dveVar6);
                            HashMap hashMap2 = eve.H;
                            hashMap2.remove(dveVar6.a);
                            zue zueVar = dveVar6.m0;
                            if (zueVar != null) {
                                zueVar.a();
                            }
                            eve.F.remove(dveVar6);
                            new File(dveVar6.b).delete();
                            if (eve.K == dveVar6) {
                                eve.K = eve.L;
                            } else if (eve.J == dveVar6) {
                                eve.J = (dve) hashMap2.get("Dark Blue");
                                z = true;
                                if (eve.I == dveVar6) {
                                    eve.q(z ? eve.J : eve.K, true, z);
                                }
                            }
                            z = false;
                            if (eve.I == dveVar6) {
                            }
                        } else if (obj instanceof cve) {
                            cve cveVar3 = (cve) obj;
                            if (eve.i0(cveVar3.b, cveVar3, false) && eve.I == cveVar3.b) {
                                eve.s1(false, false);
                                dve dveVar7 = eve.I;
                                eve.K1(dveVar7, eve.J == dveVar7, -1, null);
                            }
                        }
                    }
                    eve.x1(true, false);
                    Collections.sort(eve.F, new et9((byte) 19));
                    if (z2) {
                        jq7.e().k(jq7.x4, new Object[0]);
                    }
                    ut6 e0 = ut6.e0(i3);
                    SharedPreferences.Editor edit = a.b.getSharedPreferences("emojithemes_config_" + i3, 0).edit();
                    edit.putInt("count", arrayList.size());
                    for (int i9 = 0; i9 < arrayList.size(); i9++) {
                        i1d i1dVar2 = (i1d) arrayList.get(i9);
                        SerializedData serializedData = new SerializedData(i1dVar2.getObjectSize());
                        i1dVar2.serializeToStream(serializedData);
                        edit.putString("theme_" + i9, Utilities.f(serializedData.toByteArray()));
                    }
                    edit.apply();
                    if (arrayList.isEmpty()) {
                        e0.E0.clear();
                        jq7.e().k(jq7.d5, new Object[0]);
                        break;
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(new ae2(oz3.b(i3)));
                        for (int i10 = 0; i10 < arrayList.size(); i10++) {
                            oz3 c = oz3.c(i3, (i1d) arrayList.get(i10));
                            ae2 ae2Var = new ae2(c);
                            if (c.f.size() >= 4) {
                                arrayList4.add(ae2Var);
                            }
                        }
                        le2.s.b(new xr(e0, arrayList4, i3));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ n26(TLObject tLObject, int i, byte b) {
        this.a = b;
        this.b = tLObject;
        this.c = i;
    }
}
