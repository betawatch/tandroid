// default package

import android.os.Looper;
import android.util.SparseArray;
import android.util.StateSet;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ge implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ge(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:329:0x04f9  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0523  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        long j;
        int i2;
        int i3;
        File file;
        int i4;
        long j2;
        int i5;
        long j3;
        long j4;
        long j5;
        CharSequence T2;
        int i6;
        byte b = this.a;
        int i7 = 3;
        int i8 = 4;
        int i9 = 1;
        boolean z = false;
        boolean z2 = false;
        int i10 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                na6 na6Var = (na6) obj;
                ArrayList v = ix2.r(i10).v(11);
                String M0 = pf6.M0(2131751198, null);
                if (v != null && !v.isEmpty()) {
                    int i11 = 0;
                    while (true) {
                        if (i11 < v.size()) {
                            if (v.get(i11) instanceof TLRPC.TL_privacyValueAllowContacts) {
                                M0 = pf6.M0(2131751198, null);
                            } else {
                                if ((v.get(i11) instanceof TLRPC.TL_privacyValueAllowAll) || (v.get(i11) instanceof TLRPC.TL_privacyValueDisallowAll)) {
                                    M0 = pf6.M0(2131751199, null);
                                }
                                i11++;
                            }
                        }
                    }
                }
                na6Var.setText(ol.F2(ol.O2(M0, -1, 0, new ze(v, (byte) 0), null), true, ol.M(2.6666667f), ol.M(0.66f)));
                break;
            case 1:
                es7.f(i10).k(4, new Object[0]);
                ol.e3(new bf((gj7) obj, (byte) 1), 250L);
                break;
            case 2:
                zg7.s1(i10).d3(0, ((TLRPC.Chat) obj).id, true);
                break;
            case 3:
                ((c10) obj).b.onAudioFocusChange(i10);
                break;
            case 4:
                l40 l40Var = (l40) ((aj2) obj).c;
                String str = hic.a;
                jx4 jx4Var = ((o84) l40Var).a.C;
                n84 n84Var = new n84(i10);
                jx4Var.getClass();
                w2f.p(Looper.myLooper() == ((tmb) jx4Var.c).a.getLooper());
                jx4Var.a++;
                jx4Var.m(new w30(jx4Var, n84Var, (byte) 5));
                jx4Var.t(Integer.valueOf(i10));
                break;
            case 5:
                File file2 = (File) obj;
                Set set = q70.a;
                long currentTimeMillis = System.currentTimeMillis();
                if (d21.a) {
                    ve4.b("checkKeepMedia start task");
                }
                ArrayList arrayList = new ArrayList();
                int i12 = 0;
                boolean z3 = false;
                while (i12 < 4) {
                    if (ygc.h(i12).o()) {
                        u61 u61Var = ygc.h(i12).getMessagesController().i4;
                        arrayList.add(u61Var);
                        if (u61Var.e().size() > 0) {
                            z3 = true;
                        }
                    }
                    i12++;
                    z3 = z3;
                }
                int[] iArr = new int[4];
                boolean z4 = true;
                long j6 = Long.MAX_VALUE;
                for (int i13 = 0; i13 < 4; i13++) {
                    int i14 = mka.q().getInt(dn9.k(i13, "keep_media_type_"), u61.b(i13));
                    iArr[i13] = i14;
                    if (i14 != 2) {
                        z4 = false;
                    }
                    long a = u61.a(i14);
                    if (a < j6) {
                        j6 = a;
                    }
                }
                if (z3) {
                    z4 = false;
                }
                SparseArray h = cr5.z().h();
                long j7 = 0;
                int i15 = 0;
                int i16 = 0;
                while (i15 < h.size()) {
                    if (z4 && (h.keyAt(i15) == i9 || h.keyAt(i15) == i7)) {
                        i4 = i7;
                        j2 = currentTimeMillis;
                        i5 = i9;
                    } else {
                        int i17 = h.keyAt(i15) == i8 ? i9 : 0;
                        try {
                            File[] listFiles = ((File) h.valueAt(i15)).listFiles();
                            i4 = i7;
                            try {
                                ArrayList arrayList2 = new ArrayList();
                                if (listFiles != null) {
                                    for (int i18 = 0; i18 < listFiles.length; i18++) {
                                        if (!listFiles[i18].isDirectory() && !set.contains(listFiles[i18].getAbsolutePath())) {
                                            arrayList2.add(new t61(listFiles[i18]));
                                        }
                                    }
                                }
                                for (int i19 = 0; i19 < arrayList.size(); i19++) {
                                    ((u61) arrayList.get(i19)).g(arrayList2);
                                }
                                int i20 = 0;
                                while (i20 < arrayList2.size()) {
                                    t61 t61Var = (t61) arrayList2.get(i20);
                                    boolean z5 = t61Var.d;
                                    File file3 = t61Var.a;
                                    try {
                                        if (z5) {
                                            j4 = u61.a(iArr[i4]);
                                            j2 = currentTimeMillis;
                                        } else {
                                            j2 = currentTimeMillis;
                                            int i21 = t61Var.b;
                                            if (i21 == 2) {
                                                continue;
                                            } else {
                                                if (i21 >= 0) {
                                                    j3 = u61.a(i21);
                                                } else {
                                                    int i22 = t61Var.c;
                                                    if (i22 >= 0) {
                                                        j3 = u61.a(iArr[i22]);
                                                    } else if (i17 == 0) {
                                                        j3 = j6;
                                                    } else {
                                                        continue;
                                                    }
                                                }
                                                if (j3 != Long.MAX_VALUE) {
                                                    j4 = j3;
                                                } else {
                                                    continue;
                                                }
                                            }
                                            i20++;
                                            currentTimeMillis = j2;
                                        }
                                        long lastUsageFileTime = Utilities.getLastUsageFileTime(file3.getAbsolutePath());
                                        if (lastUsageFileTime > 316000000 && lastUsageFileTime < j5 && !set.contains(file3.getPath())) {
                                            try {
                                                if (d21.a) {
                                                    i16++;
                                                    j7 += file3.length();
                                                }
                                                file3.delete();
                                            } catch (Exception e) {
                                                ve4.g(e, true);
                                            }
                                        }
                                        i20++;
                                        currentTimeMillis = j2;
                                    } catch (Throwable th) {
                                        th = th;
                                        i5 = 1;
                                        ve4.g(th, true);
                                        i15++;
                                        i9 = i5;
                                        i7 = i4;
                                        currentTimeMillis = j2;
                                        i8 = 4;
                                    }
                                    j5 = i10 - j4;
                                }
                                j2 = currentTimeMillis;
                                i5 = 1;
                            } catch (Throwable th2) {
                                th = th2;
                                j2 = currentTimeMillis;
                                i5 = 1;
                                ve4.g(th, true);
                                i15++;
                                i9 = i5;
                                i7 = i4;
                                currentTimeMillis = j2;
                                i8 = 4;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            i4 = i7;
                        }
                    }
                    i15++;
                    i9 = i5;
                    i7 = i4;
                    currentTimeMillis = j2;
                    i8 = 4;
                }
                long j8 = currentTimeMillis;
                int i23 = i9;
                int i24 = mka.q().getInt("cache_limit", ConnectionsManager.DEFAULT_DATACENTER_ID);
                if (i24 != Integer.MAX_VALUE) {
                    long j9 = i24 == i23 ? 314572800L : (i24 << 20) * 1000;
                    long j10 = 0;
                    for (int i25 = 0; i25 < h.size(); i25++) {
                        j10 += Utilities.getDirSize(((File) h.valueAt(i25)).getAbsolutePath(), 0, true);
                    }
                    if (j10 > j9) {
                        ArrayList arrayList3 = new ArrayList();
                        for (int i26 = 0; i26 < h.size(); i26++) {
                            q70.a((File) h.valueAt(i26), arrayList3);
                        }
                        for (int i27 = 0; i27 < arrayList.size(); i27++) {
                            ((u61) arrayList.get(i27)).g(arrayList3);
                        }
                        Collections.sort(arrayList3, new ta((byte) 4));
                        j = 0;
                        int i28 = 0;
                        i2 = 0;
                        i3 = 0;
                        while (true) {
                            if (i28 < arrayList3.size()) {
                                if (((p70) arrayList3.get(i28)).b == 2) {
                                    i = i16;
                                } else {
                                    i = i16;
                                    if (((p70) arrayList3.get(i28)).e <= 0) {
                                        i2++;
                                    } else {
                                        long length = ((p70) arrayList3.get(i28)).a.length();
                                        j10 -= length;
                                        i3++;
                                        j += length;
                                        try {
                                            ((p70) arrayList3.get(i28)).a.delete();
                                        } catch (Exception unused) {
                                        }
                                        if (j10 >= j9) {
                                        }
                                    }
                                }
                                i28++;
                                i16 = i;
                            } else {
                                i = i16;
                            }
                        }
                        file = new File(file2, "acache");
                        if (file.exists()) {
                            try {
                                Utilities.clearDir(file.getAbsolutePath(), 0, i10 - 86400, false);
                            } catch (Throwable th4) {
                                ve4.g(th4, true);
                            }
                        }
                        zg7.e1().edit().putInt("lastKeepMediaCheckTime", mka.F).apply();
                        if (!d21.a) {
                            ve4.b("checkKeepMedia task end time " + (System.currentTimeMillis() - j8) + " auto deleted info: files " + i + " size " + ol.j0(j7, false, false) + "   deleted by size limit info: files " + i3 + " size " + ol.j0(j, false, false) + " unknownTimeFiles " + i2);
                            break;
                        }
                    }
                }
                i = i16;
                j = 0;
                i2 = 0;
                i3 = 0;
                file = new File(file2, "acache");
                if (file.exists()) {
                }
                zg7.e1().edit().putInt("lastKeepMediaCheckTime", mka.F).apply();
                if (!d21.a) {
                }
                break;
            case 6:
                ((t70) ((ls9) obj).b).a0(i10, true);
                break;
            case 7:
                ((x70) obj).u(i10);
                break;
            case 8:
                ge0 ge0Var = (ge0) obj;
                if (ge0Var.b) {
                    qic qicVar = ge0Var.d;
                    if (qicVar != null) {
                        qicVar.a(Boolean.valueOf(i10 < 300));
                        try {
                            ge0Var.a.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    ge0Var.c = true;
                    int max = Math.max(50, i10 - 100);
                    ol.e3(new ge((Object) ge0Var, max, (byte) 8), max);
                    break;
                }
                break;
            case 9:
                pd[] pdVarArr = (pd[]) obj;
                pd pdVar = pdVarArr[0];
                if (pdVar != null) {
                    try {
                        pdVar.setOnCancelListener(new h11(i10, z ? 1 : 0));
                        pdVarArr[0].show();
                        break;
                    } catch (Exception unused3) {
                        return;
                    }
                }
                break;
            case 10:
                tc1 tc1Var = (tc1) obj;
                fk5 fk5Var = tc1Var.d1;
                if (tc1Var.b1 != i10) {
                    tc1Var.setTimer(i10);
                    qic qicVar2 = tc1Var.r1;
                    if (qicVar2 != null) {
                        qicVar2.a(Integer.valueOf(i10));
                    }
                    if (i10 == 0) {
                        T2 = pf6.M0(tc1Var.q1 ? 2131743767 : 2131743772, null);
                        fk5Var.h = tc1Var.getMeasuredWidth();
                        fk5Var.q(false);
                        fk5Var.n(13.0f, 4.0f, 10.0f, 4.0f);
                        fk5Var.f0 = ol.M(0.0f);
                        fk5Var.e0 = -ol.M(1.0f);
                    } else if (i10 == Integer.MAX_VALUE) {
                        T2 = pf6.M0(tc1Var.q1 ? 2131743766 : 2131743771, null);
                        fk5Var.h = tc1Var.getMeasuredWidth();
                        fk5Var.q(false);
                        fk5Var.n(13.0f, 4.0f, 10.0f, 4.0f);
                        fk5Var.f0 = ol.M(0.0f);
                        fk5Var.e0 = -ol.M(1.0f);
                    } else if (i10 > 0) {
                        T2 = ol.T2(pf6.G(i10, tc1Var.q1 ? "TimerPeriodVideoSetSeconds" : "TimerPeriodPhotoSetSeconds", new Object[0]));
                        fk5Var.q(true);
                        fk5Var.h = fk5.a(T2, fk5Var.getTextPaint());
                        fk5Var.n(12.0f, 7.0f, 11.0f, 7.0f);
                        fk5Var.f0 = ol.M(2.0f);
                        fk5Var.e0 = 0.0f;
                    }
                    fk5Var.setTranslationY(((-Math.min(ol.M(34.0f), tc1Var.getEditTextHeight())) - ol.M(14.0f)) * (tc1Var instanceof sg8 ? -1.0f : 1.0f));
                    fk5Var.u(T2);
                    l79 l79Var = new l79(i10 > 0 ? R.raw.fire_on : R.raw.fire_off, ol.M(34.0f), ol.M(34.0f));
                    l79Var.start();
                    fk5Var.m(l79Var);
                    fk5Var.w();
                    tc1Var.o1 = false;
                    ol.r(tc1Var.p1);
                    tc1Var.invalidate();
                    break;
                }
                break;
            case 11:
                ((vc1) obj).a(Integer.valueOf(i10));
                break;
            case 12:
                ((vc1) obj).a(Integer.valueOf(i10));
                break;
            case 13:
                ((ek1) obj).f.c(i10);
                break;
            case 14:
                bw1 bw1Var = ((dr1) obj).g;
                if (bw1Var.pc == i10) {
                    bw1Var.hb();
                    break;
                }
                break;
            case 15:
                ((kr1) obj).a.k(this.b, 0, true, 0, true, 0);
                break;
            case 16:
                bw1 bw1Var2 = ((er1) obj).g;
                if (bw1Var2.pc == i10) {
                    bw1Var2.hb();
                    break;
                }
                break;
            case 17:
                bw1 bw1Var3 = ((dr1) obj).g;
                if (bw1Var3.pc == i10) {
                    bw1Var3.hb();
                    break;
                }
                break;
            case 18:
                bw1 bw1Var4 = ((er1) obj).g;
                if (bw1Var4.pc == i10) {
                    bw1Var4.hb();
                    break;
                }
                break;
            case 19:
                bw1 bw1Var5 = ((er1) obj).g;
                if (bw1Var5.pc == i10) {
                    bw1Var5.hb();
                    break;
                }
                break;
            case 20:
                bw1 bw1Var6 = ((pu1) obj).H0;
                bw1Var6.C0.g1(i10, bw1Var6.O4);
                break;
            case 21:
                i6 = ((e) ((lv1) obj).a).currentAccount;
                ConnectionsManager.getInstance(i6).cancelRequest(i10, true);
                break;
            case 22:
                ((rtc) obj).a(Integer.valueOf(i10));
                break;
            case 23:
                ((rtc) obj).a(Integer.valueOf(i10));
                break;
            case 24:
                zc4 zc4Var = (zc4) obj;
                String i29 = wc4.i(i10);
                if (i29 != null) {
                    wc4.e.postRunnable(new pc4(i29, zc4Var, z2 ? 1 : 0));
                    break;
                }
                break;
            case 25:
                o72 o72Var = (o72) obj;
                UndoView undoView = o72Var.Q.N;
                if (i10 == o72Var.P && undoView.isShown()) {
                    undoView.d(1, true);
                    break;
                }
                break;
            case 26:
                if9 if9Var = (if9) obj;
                if9Var.getClass();
                try {
                    ((wr1) if9Var.b).scrollBy(0, i10);
                    break;
                } catch (Throwable th5) {
                    ve4.g(th5, true);
                    return;
                }
            case 27:
                ld2 ld2Var = ((xc2) obj).a;
                int i30 = ld2Var.Q5;
                if (i10 == i30) {
                    tp0 tp0Var = (tp0) ld2Var.L5.get(i30);
                    if (tp0Var != null) {
                        eg0 eg0Var = tp0Var.s;
                        if (eg0Var != null) {
                            eg0Var.setState(StateSet.NOTHING);
                        }
                        tp0Var.c(false);
                        if (!ld2Var.T5.r1) {
                            if (tp0Var.j != null) {
                                ld2Var.o();
                            } else if (tp0Var.i != null) {
                                ld2Var.o();
                                fd2 fd2Var = ld2Var.ib;
                                if (fd2Var != null) {
                                    fd2Var.l0(ld2Var, tp0Var.i);
                                }
                            }
                        }
                    }
                    ld2Var.Q5 = -1;
                    ld2Var.r2();
                    break;
                }
                break;
            case 28:
                ConnectionsManager.lambda$onUpdateConfig$21(i10, (TLRPC.TL_config) obj);
                break;
            default:
                ky0 ky0Var = (ky0) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    ky0Var.dismiss();
                    PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "create_bot");
                    premiumPreviewFragment.setCurrentAccount(i10);
                    S.presentFragment(premiumPreviewFragment);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ge(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
